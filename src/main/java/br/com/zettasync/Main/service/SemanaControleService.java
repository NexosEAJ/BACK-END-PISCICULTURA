package br.com.zettasync.Main.service;

import br.com.zettasync.Main.dto.AquarioTanqueDTO;
import br.com.zettasync.Main.dto.ItemChecklistSemanalDTO;
import br.com.zettasync.Main.dto.RegistroDiaDTO;
import br.com.zettasync.Main.dto.SemanaControleDTO;
import br.com.zettasync.Main.entity.AquarioTanque;
import br.com.zettasync.Main.entity.ItemChecklistSemanal;
import br.com.zettasync.Main.entity.RegistroAtividade;
import br.com.zettasync.Main.entity.SemanaControle;
import br.com.zettasync.Main.enums.DiaSemana;
import br.com.zettasync.Main.repository.AquarioTanqueRepository;
import br.com.zettasync.Main.repository.SemanaControleRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class SemanaControleService {

    private static final List<DiaSemana> DIAS_UTEIS = List.of(
            DiaSemana.SEG, DiaSemana.TER, DiaSemana.QUA, DiaSemana.QUI, DiaSemana.SEX);

    private final SemanaControleRepository semanaRepository;
    private final AquarioTanqueRepository aquarioRepository;

    public SemanaControleService(SemanaControleRepository semanaRepository,
                                 AquarioTanqueRepository aquarioRepository) {
        this.semanaRepository = semanaRepository;
        this.aquarioRepository = aquarioRepository;
    }

    // Devolve a semana vigente em formato DTO. Se ela não existir, cria clonando os tanques ativos.
    // A conversão para DTO fica dentro da transação, porque itens, registros e espécies são LAZY.
    @Transactional
    public SemanaControleDTO obterOuCriarSemanaAtual() {
        LocalDate inicio = LocalDate.now()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        SemanaControle semana = semanaRepository.findByDataInicio(inicio)
                .orElseGet(() -> criarSemana(inicio));

        return paraDTO(semana);
    }

    private SemanaControle criarSemana(LocalDate inicio) {
        SemanaControle semana = new SemanaControle();
        semana.setDataInicio(inicio);
        semana.setDataFim(inicio.plusDays(4)); // sexta-feira

        for (AquarioTanque tanque : aquarioRepository.findByAtivo(true, Sort.by("nomeRecipiente"))) {
            ItemChecklistSemanal item = new ItemChecklistSemanal();
            item.setAquarioTanque(tanque);

            for (DiaSemana dia : DIAS_UTEIS) {
                item.addRegistro(new RegistroAtividade(dia));
            }

            semana.addItem(item);
        }

        // O cascade ALL persiste semana -> itens -> registros em um único save.
        return semanaRepository.save(semana);
    }

    // ---------- Conversão ENTIDADE -> DTO ----------

    private SemanaControleDTO paraDTO(SemanaControle semana) {
        SemanaControleDTO dto = new SemanaControleDTO();
        dto.setId(semana.getId());
        dto.setDataInicio(semana.getDataInicio());
        dto.setDataFim(semana.getDataFim());
        dto.setResponsaveis(new ArrayList<>(semana.getResponsaveis()));

        List<ItemChecklistSemanalDTO> itens = new ArrayList<>();
        for (ItemChecklistSemanal item : semana.getItens()) {
            itens.add(paraItemDTO(item));
        }
        // Mesma ordem da lista de tanques: por nome do recipiente.
        itens.sort(Comparator.comparing(i -> i.getAquarioTanque().getNomeRecipiente()));
        dto.setItens(itens);
        return dto;
    }

    private ItemChecklistSemanalDTO paraItemDTO(ItemChecklistSemanal item) {
        ItemChecklistSemanalDTO dto = new ItemChecklistSemanalDTO();
        dto.setAquarioTanque(paraAquarioDTO(item.getAquarioTanque()));
        dto.setObservacao(item.getObservacao());
        dto.setResponsaveis(new ArrayList<>(item.getResponsaveis()));

        // Ordem fixa SEG -> SEX, independente da ordem que o banco devolveu.
        List<RegistroAtividade> ordenados = new ArrayList<>(item.getRegistros());
        ordenados.sort(Comparator.comparing(RegistroAtividade::getDiaSemana));

        List<RegistroDiaDTO> registros = new ArrayList<>();
        for (RegistroAtividade r : ordenados) {
            registros.add(paraRegistroDTO(r));
        }
        dto.setRegistros(registros);
        return dto;
    }

    private RegistroDiaDTO paraRegistroDTO(RegistroAtividade r) {
        RegistroDiaDTO dto = new RegistroDiaDTO();
        dto.setId(r.getId());
        dto.setDiaSemana(r.getDiaSemana());
        dto.setLimpezaFeita(r.isLimpezaFeita());
        dto.setLimpezaPor(r.getLimpezaPor() != null ? r.getLimpezaPor().getNome() : null);
        dto.setLimpezaHora(r.getLimpezaHora());
        dto.setTpaFeita(r.isTpaFeita());
        dto.setTpaPor(r.getTpaPor() != null ? r.getTpaPor().getNome() : null);
        dto.setTpaHora(r.getTpaHora());
        return dto;
    }

    // Mesmo mapeamento do AquarioTanqueService. Se o DTO de tanque mudar, atualize os dois.
    private AquarioTanqueDTO paraAquarioDTO(AquarioTanque tanque) {
        AquarioTanqueDTO dto = new AquarioTanqueDTO();
        dto.setId(tanque.getId());
        dto.setNomeRecipiente(tanque.getNomeRecipiente());
        dto.setSetor(tanque.getSetor());
        dto.setEspecies(new ArrayList<>(tanque.getEspecies()));
        dto.setAtivo(tanque.isAtivo());
        return dto;
    }
}
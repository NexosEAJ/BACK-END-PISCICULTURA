package br.com.zettasync.Main.service;

import br.com.zettasync.Main.dto.SemanaControleDTO;
import br.com.zettasync.Main.entity.AquarioTanque;
import br.com.zettasync.Main.entity.SemanaControle;
import br.com.zettasync.Main.repository.AquarioTanqueRepository;
import br.com.zettasync.Main.repository.SemanaControleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SemanaControleServiceTest {

    @Mock
    private SemanaControleRepository semanaRepository;

    @Mock
    private AquarioTanqueRepository aquarioRepository;

    @InjectMocks
    private SemanaControleService service;

    private final LocalDate segundaAtual = LocalDate.now()
            .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

    @Test
    void naoCriaNada_quandoSemanaJaExiste() {
        SemanaControle existente = new SemanaControle();
        existente.setId(10L);
        existente.setDataInicio(segundaAtual);
        existente.setDataFim(segundaAtual.plusDays(4));
        when(semanaRepository.findByDataInicio(segundaAtual)).thenReturn(Optional.of(existente));

        SemanaControleDTO dto = service.obterOuCriarSemanaAtual();

        assertEquals(10L, dto.getId());
        verify(semanaRepository, never()).save(any());
        verify(aquarioRepository, never()).findByAtivo(anyBoolean(), any());
    }

    @Test
    void criaSemana_comSomenteTanquesAtivos_e_cincoRegistrosPorItem() {
        AquarioTanque tanque1 = tanque(1L, "Aquário A");
        AquarioTanque tanque2 = tanque(2L, "Aquário B");

        when(semanaRepository.findByDataInicio(segundaAtual)).thenReturn(Optional.empty());
        when(aquarioRepository.findByAtivo(eq(true), any())).thenReturn(List.of(tanque1, tanque2));
        when(semanaRepository.save(any(SemanaControle.class))).thenAnswer(inv -> {
            SemanaControle s = inv.getArgument(0);
            s.setId(99L);
            return s;
        });

        SemanaControleDTO dto = service.obterOuCriarSemanaAtual();

        assertEquals(99L, dto.getId());
        assertEquals(segundaAtual, dto.getDataInicio());
        assertEquals(segundaAtual.plusDays(4), dto.getDataFim());
        assertEquals(2, dto.getItens().size());
        dto.getItens().forEach(item -> assertEquals(5, item.getRegistros().size()));
        verify(semanaRepository, times(1)).save(any(SemanaControle.class));
    }

    @Test
    void semanaSemTanquesAtivos_criaSemanaVazia() {
        when(semanaRepository.findByDataInicio(segundaAtual)).thenReturn(Optional.empty());
        when(aquarioRepository.findByAtivo(eq(true), any())).thenReturn(List.of());
        when(semanaRepository.save(any(SemanaControle.class))).thenAnswer(inv -> inv.getArgument(0));

        SemanaControleDTO dto = service.obterOuCriarSemanaAtual();

        assertTrue(dto.getItens().isEmpty());
    }

    private AquarioTanque tanque(Long id, String nome) {
        AquarioTanque t = new AquarioTanque();
        t.setId(id);
        t.setNomeRecipiente(nome);
        t.setSetor("Salão Principal");
        t.setAtivo(true);
        return t;
    }
}
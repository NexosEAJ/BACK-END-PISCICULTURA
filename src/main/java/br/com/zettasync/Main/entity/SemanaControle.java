package br.com.zettasync.Main.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Planilha digital de uma semana (segunda a sexta). Gerada automaticamente (RF-02). */
@Entity
@Table(name = "semana_controle")
public class SemanaControle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_inicio", nullable = false, unique = true)
    private LocalDate dataInicio;

    @Column(name = "data_fim", nullable = false)
    private LocalDate dataFim;

    /** Responsáveis escalados no cabeçalho da semana (RF-06). */
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "semana_responsavel",
            joinColumns = @JoinColumn(name = "semana_id"))
    @Column(name = "responsavel", nullable = false, length = 120)
    private List<String> responsaveis = new ArrayList<>();

    @OneToMany(mappedBy = "semana", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemChecklistSemanal> itens = new ArrayList<>();

    public SemanaControle() {}

    public void addItem(ItemChecklistSemanal item) {
        item.setSemana(this);
        this.itens.add(item);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
    public List<String> getResponsaveis() { return responsaveis; }
    public void setResponsaveis(List<String> responsaveis) { this.responsaveis = responsaveis; }
    public List<ItemChecklistSemanal> getItens() { return itens; }
    public void setItens(List<ItemChecklistSemanal> itens) { this.itens = itens; }
}

package br.com.zettasync.Main.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/** Linha da planilha: um aquário/tanque dentro de uma semana, com observação e 5 registros (SEG–SEX). */
@Entity
@Table(name = "item_checklist_semanal",
        uniqueConstraints = @UniqueConstraint(columnNames = {"semana_id", "aquario_tanque_id"}))
public class ItemChecklistSemanal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "semana_id", nullable = false)
    private SemanaControle semana;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "aquario_tanque_id", nullable = false)
    private AquarioTanque aquarioTanque;

    /** Observação livre (água turva, peixe doente, filtragem...). */
    @Column(length = 1000)
    private String observacao = "";

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "item_checklist_responsavel",
            joinColumns = @JoinColumn(name = "item_id"))
    @Column(name = "responsavel", nullable = false, length = 120)
    private List<String> responsaveis = new ArrayList<>();

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RegistroAtividade> registros = new ArrayList<>();

    public ItemChecklistSemanal() {}

    public void addRegistro(RegistroAtividade registro) {
        registro.setItem(this);
        this.registros.add(registro);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public SemanaControle getSemana() { return semana; }
    public void setSemana(SemanaControle semana) { this.semana = semana; }
    public AquarioTanque getAquarioTanque() { return aquarioTanque; }
    public void setAquarioTanque(AquarioTanque aquarioTanque) { this.aquarioTanque = aquarioTanque; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
    public List<String> getResponsaveis() { return responsaveis; }
    public void setResponsaveis(List<String> responsaveis) { this.responsaveis = responsaveis; }
    public List<RegistroAtividade> getRegistros() { return registros; }
    public void setRegistros(List<RegistroAtividade> registros) { this.registros = registros; }
}

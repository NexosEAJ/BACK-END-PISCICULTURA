package br.com.zettasync.Main.entity;

import br.com.zettasync.Main.enums.DiaSemana;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/** Quadro de rotina fixa: escala e metas de cada dia da semana, editável sem mexer no código (RF-08). */
@Entity
@Table(name = "rotina_dia")
public class RotinaDia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "dia_semana", nullable = false, unique = true, length = 3)
    private DiaSemana diaSemana;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "rotina_dia_atividade",
            joinColumns = @JoinColumn(name = "rotina_dia_id"))
    @Column(name = "atividade", nullable = false, length = 300)
    private List<String> atividades = new ArrayList<>();

    @Column(nullable = false)
    private boolean ativo = true;

    public RotinaDia() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public DiaSemana getDiaSemana() { return diaSemana; }
    public void setDiaSemana(DiaSemana diaSemana) { this.diaSemana = diaSemana; }
    public List<String> getAtividades() { return atividades; }
    public void setAtividades(List<String> atividades) { this.atividades = atividades; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}

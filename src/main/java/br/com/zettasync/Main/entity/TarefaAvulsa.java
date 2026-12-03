package br.com.zettasync.Main.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Tarefa diária criada na hora por qualquer membro (RF-05). */
@Entity
@Table(name = "tarefa_avulsa")
public class TarefaAvulsa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(length = 1000)
    private String descricao;

    @Column(name = "data_prevista", nullable = false)
    private LocalDate dataPrevista;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "criado_por_id", nullable = false)
    private Usuario criadoPor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsavel_id")
    private Usuario responsavel;

    @Column(nullable = false)
    private boolean concluida = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concluida_por_id")
    private Usuario concluidaPor;

    @Column(name = "horario_conclusao")
    private LocalDateTime horarioConclusao;

    public TarefaAvulsa() {}

    public void concluir(Usuario usuario) {
        this.concluida = true;
        this.concluidaPor = usuario;
        this.horarioConclusao = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getDataPrevista() { return dataPrevista; }
    public void setDataPrevista(LocalDate dataPrevista) { this.dataPrevista = dataPrevista; }
    public Usuario getCriadoPor() { return criadoPor; }
    public void setCriadoPor(Usuario criadoPor) { this.criadoPor = criadoPor; }
    public Usuario getResponsavel() { return responsavel; }
    public void setResponsavel(Usuario responsavel) { this.responsavel = responsavel; }
    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }
    public Usuario getConcluidaPor() { return concluidaPor; }
    public void setConcluidaPor(Usuario concluidaPor) { this.concluidaPor = concluidaPor; }
    public LocalDateTime getHorarioConclusao() { return horarioConclusao; }
    public void setHorarioConclusao(LocalDateTime horarioConclusao) { this.horarioConclusao = horarioConclusao; }
}

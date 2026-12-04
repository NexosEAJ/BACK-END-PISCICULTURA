package br.com.zettasync.Main.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TarefaAvulsaDTO {
    private Long id;
    private String titulo;
    private String descricao;
    private LocalDate dataPrevista;
    private String criadoPor;
    private String responsavel;
    private boolean concluida;
    private String concluidaPor;
    private LocalDateTime horarioConclusao;

    public TarefaAvulsaDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getDataPrevista() { return dataPrevista; }
    public void setDataPrevista(LocalDate dataPrevista) { this.dataPrevista = dataPrevista; }
    public String getCriadoPor() { return criadoPor; }
    public void setCriadoPor(String criadoPor) { this.criadoPor = criadoPor; }
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
    public boolean isConcluida() { return concluida; }
    public void setConcluida(boolean concluida) { this.concluida = concluida; }
    public String getConcluidaPor() { return concluidaPor; }
    public void setConcluidaPor(String concluidaPor) { this.concluidaPor = concluidaPor; }
    public LocalDateTime getHorarioConclusao() { return horarioConclusao; }
    public void setHorarioConclusao(LocalDateTime horarioConclusao) { this.horarioConclusao = horarioConclusao; }
}

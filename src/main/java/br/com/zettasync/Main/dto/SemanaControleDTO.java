package br.com.zettasync.Main.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SemanaControleDTO {
    private Long id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private List<String> responsaveis = new ArrayList<>();
    private List<ItemChecklistSemanalDTO> itens = new ArrayList<>();

    public SemanaControleDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
    public List<String> getResponsaveis() { return responsaveis; }
    public void setResponsaveis(List<String> responsaveis) { this.responsaveis = responsaveis; }
    public List<ItemChecklistSemanalDTO> getItens() { return itens; }
    public void setItens(List<ItemChecklistSemanalDTO> itens) { this.itens = itens; }
}

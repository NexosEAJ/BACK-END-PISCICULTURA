package br.com.zettasync.Main.dto;

import java.util.ArrayList;
import java.util.List;

public class ItemChecklistSemanalDTO {
    private AquarioTanqueDTO aquarioTanque;
    private String observacao;
    private List<String> responsaveis = new ArrayList<>();
    private List<RegistroDiaDTO> registros = new ArrayList<>();

    public ItemChecklistSemanalDTO() {}

    public AquarioTanqueDTO getAquarioTanque() { return aquarioTanque; }
    public void setAquarioTanque(AquarioTanqueDTO aquarioTanque) { this.aquarioTanque = aquarioTanque; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
    public List<String> getResponsaveis() { return responsaveis; }
    public void setResponsaveis(List<String> responsaveis) { this.responsaveis = responsaveis; }
    public List<RegistroDiaDTO> getRegistros() { return registros; }
    public void setRegistros(List<RegistroDiaDTO> registros) { this.registros = registros; }
}

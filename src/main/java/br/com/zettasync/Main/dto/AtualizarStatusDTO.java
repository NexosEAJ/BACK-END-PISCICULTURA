package br.com.zettasync.Main.dto;

// DTO (Data Transfer Object) = "caixinha" de dados que viaja entre o Angular e a API.
// Este DTO é usado só no PATCH /aquarios-tanques/{id}/status.
// O Angular envia um JSON assim:  { "ativo": false }
// O Spring converte esse JSON automaticamente em um objeto desta classe.
public class AtualizarStatusDTO {

    private Boolean ativo;

    public AtualizarStatusDTO() {}

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
}

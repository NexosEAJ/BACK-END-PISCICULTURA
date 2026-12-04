package br.com.zettasync.Main.dto;

import br.com.zettasync.Main.enums.DiaSemana;

import java.time.LocalDateTime;

//É referente a classe RegistroAtividade, só está esse nome pois no contrato JSON tem esse nome, então para não dar erro foi mudado no DTO


public class RegistroDiaDTO {
    private Long id;
    private DiaSemana diaSemana;
    private boolean limpezaFeita;
    private String limpezaPor;
    private LocalDateTime limpezaHora;
    private boolean tpaFeita;
    private String tpaPor;
    private LocalDateTime tpaHora;

    public RegistroDiaDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public DiaSemana getDiaSemana() { return diaSemana; }
    public void setDiaSemana(DiaSemana diaSemana) { this.diaSemana = diaSemana; }
    public boolean isLimpezaFeita() { return limpezaFeita; }
    public void setLimpezaFeita(boolean limpezaFeita) { this.limpezaFeita = limpezaFeita; }
    public String getLimpezaPor() { return limpezaPor; }
    public void setLimpezaPor(String limpezaPor) { this.limpezaPor = limpezaPor; }
    public LocalDateTime getLimpezaHora() { return limpezaHora; }
    public void setLimpezaHora(LocalDateTime limpezaHora) { this.limpezaHora = limpezaHora; }
    public boolean isTpaFeita() { return tpaFeita; }
    public void setTpaFeita(boolean tpaFeita) { this.tpaFeita = tpaFeita; }
    public String getTpaPor() { return tpaPor; }
    public void setTpaPor(String tpaPor) { this.tpaPor = tpaPor; }
    public LocalDateTime getTpaHora() { return tpaHora; }
    public void setTpaHora(LocalDateTime tpaHora) { this.tpaHora = tpaHora; }
}

package br.com.zettasync.Main.dto;

import java.util.ArrayList;
import java.util.List;

public class AquarioTanqueDTO {
    private Long id;
    private String nomeRecipiente;
    private String setor;
    private List<String> especies = new ArrayList<>();
    private boolean ativo = true;

    public AquarioTanqueDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeRecipiente() { return nomeRecipiente; }
    public void setNomeRecipiente(String nomeRecipiente) { this.nomeRecipiente = nomeRecipiente; }
    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }
    public List<String> getEspecies() { return especies; }
    public void setEspecies(List<String> especies) { this.especies = especies; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}

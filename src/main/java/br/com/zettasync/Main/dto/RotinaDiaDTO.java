package br.com.zettasync.Main.dto;

import br.com.zettasync.Main.enums.DiaSemana;

import java.util.ArrayList;
import java.util.List;

public class RotinaDiaDTO {
    private Long id;
    private DiaSemana diaSemana;
    private List<String> atividades = new ArrayList<>();
    private boolean ativo = true;

    public RotinaDiaDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public DiaSemana getDiaSemana() { return diaSemana; }
    public void setDiaSemana(DiaSemana diaSemana) { this.diaSemana = diaSemana; }
    public List<String> getAtividades() { return atividades; }
    public void setAtividades(List<String> atividades) { this.atividades = atividades; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}

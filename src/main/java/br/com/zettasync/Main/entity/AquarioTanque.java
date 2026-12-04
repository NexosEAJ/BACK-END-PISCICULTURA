package br.com.zettasync.Main.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Recipiente do laboratório (aquário, tanque de alvenaria, caixa-d'água, plantas aquáticas).
 * Nunca é apagado: desativar (ativo = false) preserva o histórico (RF-01).
 */
@Entity
@Table(name = "aquario_tanque")//diz o nome da tabela no banco de dados
public class AquarioTanque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//marca o id como auto incremental
    private Long id;

    @Column(name = "nome_recipiente", nullable = false, length = 150)//marca que é uma coluna da tabela
    private String nomeRecipiente;

    /** Ex.: "Salão Principal (Aquários)", "Quarentenário"... (string, conforme contrato JSON). */
    @Column(nullable = false, length = 100)
    private String setor;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "aquario_tanque_especie",
            joinColumns = @JoinColumn(name = "aquario_tanque_id"))
    @Column(name = "especie", nullable = false, length = 120)
    private List<String> especies = new ArrayList<>();

    @Column(nullable = false)
    private boolean ativo = true;

    public AquarioTanque() {}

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

package br.com.zettasync.Main.entity;

import br.com.zettasync.Main.enums.DiaSemana;
import br.com.zettasync.Main.enums.TipoAtividade;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Célula da planilha: um dia (SEG–SEX) de um item, com o estado de L e TPA
 * (equivale ao "RegistroDia" do contrato JSON).
 */
@Entity
@Table(name = "registro_atividade",
        uniqueConstraints = @UniqueConstraint(columnNames = {"item_id", "dia_semana"}))
public class RegistroAtividade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_id", nullable = false)
    private ItemChecklistSemanal item;

    @Enumerated(EnumType.STRING)
    @Column(name = "dia_semana", nullable = false, length = 3)
    private DiaSemana diaSemana;

    // ---- Limpeza (L) ----
    @Column(name = "limpeza_feita", nullable = false)
    private boolean limpezaFeita = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "limpeza_por_id")
    private Usuario limpezaPor;

    @Column(name = "limpeza_hora")
    private LocalDateTime limpezaHora;

    // ---- Troca Parcial de Água (TPA) ----
    @Column(name = "tpa_feita", nullable = false)
    private boolean tpaFeita = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tpa_por_id")
    private Usuario tpaPor;

    @Column(name = "tpa_hora")
    private LocalDateTime tpaHora;

    public RegistroAtividade() {}

    public RegistroAtividade(DiaSemana diaSemana) { this.diaSemana = diaSemana; }

    /** Marca L ou TPA gravando operador e horário. */
    public void marcar(TipoAtividade tipo, Usuario usuario) {
        LocalDateTime agora = LocalDateTime.now();
        if (tipo == TipoAtividade.LIMPEZA) {
            limpezaFeita = true; limpezaPor = usuario; limpezaHora = agora;
        } else {
            tpaFeita = true; tpaPor = usuario; tpaHora = agora;
        }
    }

    /** Desmarca L ou TPA (o log de auditoria é gravado à parte, em LogRegistroAtividade). */
    public void desfazer(TipoAtividade tipo) {
        if (tipo == TipoAtividade.LIMPEZA) {
            limpezaFeita = false; limpezaPor = null; limpezaHora = null;
        } else {
            tpaFeita = false; tpaPor = null; tpaHora = null;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ItemChecklistSemanal getItem() { return item; }
    public void setItem(ItemChecklistSemanal item) { this.item = item; }
    public DiaSemana getDiaSemana() { return diaSemana; }
    public void setDiaSemana(DiaSemana diaSemana) { this.diaSemana = diaSemana; }
    public boolean isLimpezaFeita() { return limpezaFeita; }
    public void setLimpezaFeita(boolean limpezaFeita) { this.limpezaFeita = limpezaFeita; }
    public Usuario getLimpezaPor() { return limpezaPor; }
    public void setLimpezaPor(Usuario limpezaPor) { this.limpezaPor = limpezaPor; }
    public LocalDateTime getLimpezaHora() { return limpezaHora; }
    public void setLimpezaHora(LocalDateTime limpezaHora) { this.limpezaHora = limpezaHora; }
    public boolean isTpaFeita() { return tpaFeita; }
    public void setTpaFeita(boolean tpaFeita) { this.tpaFeita = tpaFeita; }
    public Usuario getTpaPor() { return tpaPor; }
    public void setTpaPor(Usuario tpaPor) { this.tpaPor = tpaPor; }
    public LocalDateTime getTpaHora() { return tpaHora; }
    public void setTpaHora(LocalDateTime tpaHora) { this.tpaHora = tpaHora; }
}

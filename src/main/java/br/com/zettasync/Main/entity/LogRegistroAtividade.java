package br.com.zettasync.Main.entity;

import br.com.zettasync.Main.enums.AcaoLog;
import br.com.zettasync.Main.enums.TipoAtividade;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/** Trilha de auditoria: quem marcou/desmarcou L ou TPA e quando (RF-03 e RF-04). Somente inserção. */
@Entity
@Table(name = "log_registro_atividade")
public class LogRegistroAtividade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "registro_id", nullable = false)
    private RegistroAtividade registro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoAtividade tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private AcaoLog acao;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    public LogRegistroAtividade() {}

    public LogRegistroAtividade(RegistroAtividade registro, TipoAtividade tipo, AcaoLog acao, Usuario usuario) {
        this.registro = registro;
        this.tipo = tipo;
        this.acao = acao;
        this.usuario = usuario;
    }

    @PrePersist
    void antesDePersistir() {
        if (dataHora == null) dataHora = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public RegistroAtividade getRegistro() { return registro; }
    public void setRegistro(RegistroAtividade registro) { this.registro = registro; }
    public TipoAtividade getTipo() { return tipo; }
    public void setTipo(TipoAtividade tipo) { this.tipo = tipo; }
    public AcaoLog getAcao() { return acao; }
    public void setAcao(AcaoLog acao) { this.acao = acao; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}

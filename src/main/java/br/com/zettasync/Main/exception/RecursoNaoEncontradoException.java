package br.com.zettasync.Main.exception;

public class RecursoNaoEncontradoException extends RuntimeException {

    // A mensagem passada aqui será enviada ao Angular dentro do JSON de erro.
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

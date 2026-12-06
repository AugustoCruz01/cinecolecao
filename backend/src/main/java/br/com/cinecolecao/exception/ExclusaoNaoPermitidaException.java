
package br.com.cinecolecao.exception;

public class ExclusaoNaoPermitidaException extends RuntimeException {

    public ExclusaoNaoPermitidaException(String mensagem) {
        super(mensagem);
    }
}

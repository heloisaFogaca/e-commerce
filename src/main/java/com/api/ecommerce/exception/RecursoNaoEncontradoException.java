package com.api.ecommerce.exception;

/**
 * Lançada quando um usuário, produto ou outro registro buscado pelo id não existe.
 * Os controllers devolvem 404 (Not Found) nesse caso.
 */
public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

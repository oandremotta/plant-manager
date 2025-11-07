package br.edu.infnet.andremottaapi.exceptions.Research;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException(String email) {
        super("O e-mail '" + email + "' já está em uso.");
    }
}

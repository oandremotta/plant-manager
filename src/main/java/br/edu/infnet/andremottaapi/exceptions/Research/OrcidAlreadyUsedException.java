package br.edu.infnet.andremottaapi.exceptions.Research;

public class OrcidAlreadyUsedException extends RuntimeException {
    public OrcidAlreadyUsedException(String orcid) {
        super("O ORCID '" + orcid + "' já está em uso.");
    }
}

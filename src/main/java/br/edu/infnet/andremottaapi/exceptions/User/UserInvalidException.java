package br.edu.infnet.andremottaapi.exceptions.User;

public class UserInvalidException extends RuntimeException {
    public UserInvalidException(String message) {
        super(message);
    }
}

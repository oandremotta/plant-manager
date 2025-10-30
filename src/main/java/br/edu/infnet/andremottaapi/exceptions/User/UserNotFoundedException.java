package br.edu.infnet.andremottaapi.exceptions.User;

public class UserNotFoundedException extends  RuntimeException {
    public UserNotFoundedException(String message) {
        super(message);
    }
}

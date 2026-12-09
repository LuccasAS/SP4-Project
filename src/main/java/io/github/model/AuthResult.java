package io.github.model;

public record AuthResult(AuthStatus status, User user) {

    public boolean isSuccess() {
        return status == AuthStatus.SUCCESS;
    }

    public String getMessage() {
        return status.getMessage();
    }
}

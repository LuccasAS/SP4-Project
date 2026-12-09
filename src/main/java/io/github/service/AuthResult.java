package io.github.service;

import io.github.model.User;

public record AuthResult(AuthStatus status, User user) {

    public boolean isSuccess() {
        return status == AuthStatus.SUCCESS;
    }

    public String getMessage() {
        return status.getMessage();
    }
}

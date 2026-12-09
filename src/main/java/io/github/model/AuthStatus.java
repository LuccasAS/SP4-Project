package io.github.model;

import io.github.service.UserService;

public enum AuthStatus {
    SUCCESS("OK"),
    EMPTY_FIELDS("Udfyld alle felter."),
    INVALID_CREDENTIALS("Forkert brugernavn eller password."),
    INVALID_USERNAME("Brugernavnet skal være " + UserService.MIN_USERNAME_LENGTH + "-" + UserService.MAX_USERNAME_LENGTH
            + " tegn og må kun indeholde bogstaver, tal, _ . og -"),
    USERNAME_TAKEN("Brugernavnet er allerede taget."),
    PASSWORD_TOO_SHORT("Passwordet skal være mindst " + UserService.MIN_PASSWORD_LENGTH + " tegn."),
    PASSWORD_TOO_LONG("Passwordet må højst være " + UserService.MAX_PASSWORD_LENGTH + " tegn."),
    PASSWORDS_DO_NOT_MATCH("De to passwords er ikke ens."),
    DATABASE_ERROR("Der skete en fejl med databasen. Prøv igen.");

    private final String message;

    AuthStatus(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

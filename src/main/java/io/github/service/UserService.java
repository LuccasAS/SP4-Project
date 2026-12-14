package io.github.service;

import io.github.model.AuthResult;
import io.github.model.AuthStatus;
import io.github.model.User;
import io.github.repositories.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

import java.util.HashMap;
import java.util.regex.Pattern;


public class UserService {
    public static final int MIN_USERNAME_LENGTH = 3;
    public static final int MAX_USERNAME_LENGTH = 32;
    public static final int MIN_PASSWORD_LENGTH = 6;
    public static final int MAX_PASSWORD_LENGTH = 64;
    private static final Pattern USERNAME_PATTERN =
            Pattern.compile("[a-zA-Z0-9æøåÆØÅ_.-]{" + MIN_USERNAME_LENGTH + "," + MAX_USERNAME_LENGTH + "}");

    private final UserRepository userRepository;
    private final HashMap<String, User> users;
    private User currentUser = null;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.users = userRepository.loadAllBlocking();
    }

    public AuthResult login(String username, String password) {
        if (isBlank(username) || isBlank(password)) {
            return new AuthResult(AuthStatus.EMPTY_FIELDS, null);
        }

        User user = users.get(username.trim().toLowerCase());
        if (user == null || !BCrypt.checkpw(password, user.passwordHash())) {
            return new AuthResult(AuthStatus.INVALID_CREDENTIALS, null);
        }

        currentUser = user;
        return new AuthResult(AuthStatus.SUCCESS, user);
    }

    public AuthResult register(String username, String password, String repeatPassword, boolean isTeacher) {
        AuthStatus validation = validateRegistration(username, password, repeatPassword);
        if (validation != AuthStatus.SUCCESS) {
            return new AuthResult(validation, null);
        }

        String trimmedUsername = username.trim();
        if (users.containsKey(trimmedUsername.toLowerCase())) {
            return new AuthResult(AuthStatus.USERNAME_TAKEN, null);
        }

        String hash = BCrypt.hashpw(password, BCrypt.gensalt());
        User user = userRepository.createBlocking(trimmedUsername, hash, isTeacher);
        if (user == null) {
            return new AuthResult(AuthStatus.DATABASE_ERROR, null);
        }

        users.put(trimmedUsername.toLowerCase(), user);
        currentUser = user;
        return new AuthResult(AuthStatus.SUCCESS, user);
    }

    public AuthStatus validateRegistration(String username, String password, String repeatPassword) {
        if (isBlank(username) || isBlank(password) || isBlank(repeatPassword)) {
            return AuthStatus.EMPTY_FIELDS;
        }
        String trimmedUsername = username.trim();
        if (!USERNAME_PATTERN.matcher(trimmedUsername).matches()) {
            return AuthStatus.INVALID_USERNAME;
        }
        if (password.length() < MIN_PASSWORD_LENGTH) {
            return AuthStatus.PASSWORD_TOO_SHORT;
        }
        if (password.length() > MAX_PASSWORD_LENGTH) {
            return AuthStatus.PASSWORD_TOO_LONG;
        }
        if (!password.equals(repeatPassword)) {
            return AuthStatus.PASSWORDS_DO_NOT_MATCH;
        }
        return AuthStatus.SUCCESS;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}

package io.github.model;

public record User(int id, String username, String passwordHash, boolean isTeacher) {

}

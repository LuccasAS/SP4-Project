package io.github.repositories;

import io.github.model.User;
import io.github.util.SQLConnection;

import java.util.HashMap;

public class UserRepository extends Repository {


    public UserRepository(SQLConnection sqlConnection) {
        super(sqlConnection);
    }

    @Override
    protected void createTableBlocking() {
        sqlConnection.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id            INT NOT NULL AUTO_INCREMENT,
                    username      VARCHAR(32)  NOT NULL,
                    password_hash VARCHAR(255) NOT NULL,
                    is_teacher    BOOLEAN      NOT NULL,
                    PRIMARY KEY (id),
                    UNIQUE KEY uq_username (username)
                    )""");
    }

    public HashMap<String, User> loadAllBlocking() {
        createTableBlocking();

        HashMap<String, User> users = new HashMap<>();
        sqlConnection.query("SELECT * FROM users", rs -> {
            User user = new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password_hash"),
                    rs.getBoolean("is_teacher"));
            users.put(user.username().toLowerCase(), user);
        });
        return users;
    }

    public User createBlocking(String username, String passwordHash, boolean isTeacher) {
        int id = sqlConnection.insert(
                "INSERT INTO users (username, password_hash, is_teacher) VALUES (?, ?, ?)",
                username, passwordHash, isTeacher);
        if (id < 0) {
            return null;
        }
        return new User(id, username, passwordHash, isTeacher);
    }
}

package io.github.repositories;

import io.github.util.SQLConnection;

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
}

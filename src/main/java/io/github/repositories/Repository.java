package io.github.repositories;


import io.github.util.SQLConnection;

public abstract class Repository {

    protected final SQLConnection sqlConnection;

    public Repository(SQLConnection sqlConnection) {
        this.sqlConnection = sqlConnection;
    }

    protected abstract void createTableBlocking();

}

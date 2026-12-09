package io.github.repositories;


import io.github.util.AsyncQueueTaskRunner;
import io.github.util.SQLConnection;

public abstract class Repository extends AsyncQueueTaskRunner {
    private static final int THREADS = 1;
    private static final int SHUTDOWN_TIMEOUT_SECONDS = 4;

    protected final SQLConnection sqlConnection;

    public Repository(SQLConnection sqlConnection) {
        super(THREADS, SHUTDOWN_TIMEOUT_SECONDS);
        this.sqlConnection = sqlConnection;
    }

    protected abstract void createTableBlocking();

    protected void queue(Runnable task) {
        addTask(task);

    }

}

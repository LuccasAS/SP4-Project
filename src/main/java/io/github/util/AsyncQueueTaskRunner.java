package io.github.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AsyncQueueTaskRunner {
    private final static AtomicInteger THREAD_COUNTER = new AtomicInteger(0);
    private final int disableTimeout;
    private final AtomicBoolean disabled = new AtomicBoolean(false);

    private ExecutorService executorService;


    public AsyncQueueTaskRunner(int threads, int disableTimeout) {
        initExecutor(threads);
        this.disableTimeout = disableTimeout;
    }

    public void shutdown() {
        if (!disabled.compareAndSet(false, true)) {
            return;
        }
        executorService.shutdown();
        try {
            executorService.awaitTermination(disableTimeout, TimeUnit.SECONDS);
            if (!executorService.isTerminated()) {
                executorService.shutdownNow();
            }
            disabled.set(true);
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }

    protected void addTask(Runnable task) {
        executorService.submit(task);
    }

    private void initExecutor(int threads) {
        ThreadFactory factory = r -> {
            Thread thread = new Thread(r,"snake-async-" + THREAD_COUNTER.incrementAndGet());
            thread.setDaemon(true);
            return thread;
        };
        executorService = Executors.newFixedThreadPool(threads, factory);
    }


}
package io.github.GUI;

import io.github.logic.*;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextInputDialog;
import javafx.scene.paint.Color;

/** Tegner spillet og kører det. Kan lægges direkte ind i en Scene eller et layout. */
public class GameView extends Canvas {
    private static final int CELL_SIZE = 25;
    private static final long TICK_NANOS = 150_000_000L;   // 150 ms pr. skridt

    private final GameMode gameMode;
    private final GraphicsContext gc = getGraphicsContext2D();

    private final AnimationTimer loop = new AnimationTimer() {
        private long lastTick = 0;

        @Override
        public void handle(long now) {
            if (now - lastTick < TICK_NANOS) return;
            lastTick = now;

            gameMode.tick();
            draw();

            if (gameMode.isGameOver()) {
                stop();
            } else if (gameMode instanceof QuizMode quiz && quiz.isWaitingForAnswer()) {
                stop();
                // dialoger må ikke vises midt i en animation, så det sker lige efter
                Platform.runLater(() -> askQuestion(quiz));
            }
        }
    };

    public GameView(GameMode gameMode) {
        super(gameMode.getBoard().getWidth() * CELL_SIZE, gameMode.getBoard().getHeight() * CELL_SIZE);
        this.gameMode = gameMode;

        setFocusTraversable(true);
        setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> gameMode.changeDirection(Direction.UP);
                case DOWN -> gameMode.changeDirection(Direction.DOWN);
                case LEFT -> gameMode.changeDirection(Direction.LEFT);
                case RIGHT -> gameMode.changeDirection(Direction.RIGHT);
            }
        });
        draw();
    }

    public void start() {
        loop.start();
        requestFocus();   // ellers modtager canvas ikke tastetryk
    }

    private void askQuestion(QuizMode quiz) {
        TextInputDialog dialog = new TextInputDialog();
        //dialog.setHeaderText(quiz.getPendingQuestion().getText());
        quiz.answer(dialog.showAndWait().orElse(""));
        draw();
        if (!quiz.isGameOver()) start();
    }

    private void draw() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, getWidth(), getHeight());

        gc.setFill(Color.RED);
        for (Item item : gameMode.getBoard().getItems()) {
            gc.fillOval(item.getCell().getX() * CELL_SIZE, item.getCell().getY() * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        }

        gc.setFill(Color.LIMEGREEN);
        for (Cell cell : gameMode.getSnake().getBody()) {
            gc.fillRect(cell.getX() * CELL_SIZE, cell.getY() * CELL_SIZE, CELL_SIZE - 1, CELL_SIZE - 1);
        }

        gc.setFill(Color.WHITE);
        gc.fillText("Score: " + gameMode.getScore(), 5, 15);
        if (gameMode.isGameOver()) {
            gc.fillText("GAME OVER", getWidth() / 2 - 30, getHeight() / 2);
        }
    }
}

package io.github.GUI;

import io.github.logic.Item;
import io.github.logic.Fruit;
import io.github.logic.Direction;
import io.github.logic.GameMode;
import io.github.logic.QuizMode;
import io.github.logic.SnakeRenderer;
import io.github.model.Question;
import io.github.service.HighScoreService;
import io.github.service.TriviaService;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.geometry.VPos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.util.ArrayList;

public class GameView extends Canvas {
    private final int cellSize;                             // beregnes så brættet passer i vinduet
    private static final int HUD_HEIGHT = 50;                // højden på bjælken i toppen
    private static final long TICK_NANOS = 150_000_000L;     // 150 ms pr. skridt

    // Farver som i Google Snake
    private static final Color LIGHT_GREEN = Color.web("#AAD751");
    private static final Color DARK_GREEN  = Color.web("#A2D149");
    private static final Color HUD_COLOR_GREEN   = Color.web("#4A752C");

    private final GameMode gameMode;
    private final GraphicsContext gc = getGraphicsContext2D();
    private final SnakeRenderer renderer;
    private final Runnable onBack;
    private final Runnable onRetry;
    private final Stage window;
    private final HighScoreService highScoreService;
    private final Image itemIcon = new Image(getClass().getResourceAsStream("/images/" + SnakeRenderer.itemFile));

    private long lastTick = 0;

    public GameView(GameMode gameMode, Runnable onBack, Runnable onRetry, Stage window, HighScoreService highScoreService) {
        super(gameMode.getBoard().getWidth() * cellSizeFor(gameMode),
                gameMode.getBoard().getHeight() * cellSizeFor(gameMode) + HUD_HEIGHT);
        this.gameMode = gameMode;
        this.cellSize = cellSizeFor(gameMode);
        this.renderer = new SnakeRenderer(cellSize);
        this.onBack = onBack;
        this.onRetry = onRetry;
        this.window = window;
        this.highScoreService = highScoreService;

        setFocusTraversable(true);
        setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> gameMode.changeDirection(Direction.UP);
                case DOWN -> gameMode.changeDirection(Direction.DOWN);
                case LEFT -> gameMode.changeDirection(Direction.LEFT);
                case RIGHT -> gameMode.changeDirection(Direction.RIGHT);
            }
        });
        draw(1.0);
    }

    /*
     * Logikken (gameMode.tick) kører stadig kun hver TICK_NANOS,
     * men vi tegner i HVER frame (60+ gange i sekundet) og lader slangen
     * glide mellem sin gamle og nye position. Det giver en glat bevægelse.
     */
    private final AnimationTimer loop = new AnimationTimer() {
        @Override
        public void handle(long now) {
            if (!isPaused() && now - lastTick >= TICK_NANOS) {
                gameMode.tick();
                // Ved game over flyttede slangen sig ikke, så animationen skal ikke starte forfra
                lastTick = gameMode.isGameOver() ? now - TICK_NANOS : now;
            }

            double progress = Math.min(1.0, (now - lastTick) / (double) TICK_NANOS);
            draw(progress);

            // Stop først når slangen er helt fremme, så den når itemmet før spørgsmålet kommer
            if (isPaused() && progress >= 1.0) {
                stop();
                if (gameMode instanceof QuizMode quiz && quiz.isWaitingForAnswer()) {
                    // dialoger må ikke vises midt i en animation, så det sker lige efter
                    Platform.runLater(() -> askQuestion(quiz));
                }
            }
        }
    };

    // Største cellestørrelse hvor hele brættet + HUD kan være i vinduet
    private static int cellSizeFor(GameMode gameMode) {
        int byWidth = View.SCENE_WIDTH / gameMode.getBoard().getWidth();
        int byHeight = (View.SCENE_HEIGHT - HUD_HEIGHT) / gameMode.getBoard().getHeight();
        return Math.min(byWidth, byHeight);
    }

    public void start() {
        loop.start();
        requestFocus();   // ellers modtager canvas ikke tastetryk
    }

    private boolean isPaused() {
        return gameMode.isGameOver()
                || (gameMode instanceof QuizMode quiz && quiz.isWaitingForAnswer());
    }

    private void askQuestion(QuizMode quiz) {
        QuestionView questionView = new QuestionView(quiz);
        questionView.display();
        draw(1.0);
        if (!quiz.isGameOver()) start();
    }

    // ---------- tegning ----------

    private void draw(double progress) {
        gc.save();
        gc.translate(0, HUD_HEIGHT);   // brættet tegnes under bjælken

        drawBackground();

        for (Item item : gameMode.getBoard().getItems()) {
            if (item instanceof Fruit) {
                renderer.drawFruit(gc, item.getCell());
            } else {
                gc.setFill(Color.RED);
                gc.fillOval(item.getCell().getX() * cellSize, item.getCell().getY() * cellSize, cellSize, cellSize);
            }
        }

        renderer.drawSnake(gc, gameMode.getSnake(), progress);

        gc.restore();

        drawHud();
    }

    //Skakbrætmønster i grid
    private void drawBackground() {
        int width = gameMode.getBoard().getWidth();
        int height = gameMode.getBoard().getHeight();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                gc.setFill((x + y) % 2 == 0 ? LIGHT_GREEN : DARK_GREEN);
                gc.fillRect(x * cellSize, y * cellSize, cellSize, cellSize);
            }
        }
    }

    //Øverste bjælke
    private void drawHud() {
        gc.setFill(HUD_COLOR_GREEN);
        gc.fillRect(0, 0, getWidth(), HUD_HEIGHT);

        double iconSize = 36; //Størrelse af ikonet i venstre hjørne
        double iconY = (HUD_HEIGHT - iconSize) / 2;
        gc.drawImage(itemIcon, 10, iconY, iconSize, iconSize);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        gc.setTextBaseline(VPos.CENTER);
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText(String.valueOf(gameMode.getScore()), 10 + iconSize + 8, HUD_HEIGHT / 2.0);

        if (gameMode.isGameOver()) {
            highScoreService.saveScore(gameMode.getScore(), gameMode.getType());
            GameOverView gameOverView = new GameOverView(onBack, onRetry, highScoreService);
            gameOverView.gameOverMenu(window);
        }
    }
}
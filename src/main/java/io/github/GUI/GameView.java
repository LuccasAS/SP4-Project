package io.github.GUI;

import io.github.logic.*;
import io.github.model.HighScore;
import io.github.service.HighScoreService;
import io.github.service.TriviaService;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class GameView extends Canvas {
    private final int cellSize;                             // beregnes så brættet passer i vinduet
    private static final int HUD_HEIGHT = 50;                // højden på bjælken i toppen
    private static final long TICK_NANOS = 150_000_000L;     // 150 ms pr. skridt

    private static final Color[] BG_COLORS = {
            Color.web("#FFE3D3"),
            Color.web("#FFF3E2"),
            Color.web("#FFD2BD"),
            Color.web("#FCE0DA"),
            Color.web("#FFE9C7"),
    };
    private static final Color GRID_LINE_COLOR = Color.WHITE;
    private static final double GRID_LINE_WIDTH = 4;   //Tykkelsen på stregerne mellem felterne
    private static final Color HUD_COLOR = Color.web("#E8743B");

    private final GameMode gameMode;
    private final GraphicsContext gc = getGraphicsContext2D();
    private final SnakeRenderer renderer;
    private final Runnable onBack;
    private final Runnable onRetry;
    private final Stage window;
    private final HighScoreService highScoreService;
    private final TriviaService triviaService;
    private final int currentHighScore;
    private final Image itemIcon = new Image(getClass().getResourceAsStream("/images/" + SnakeRenderer.itemFile));

    private long lastTick = 0;

    public GameView(GameMode gameMode, Runnable onBack, Runnable onRetry, Stage window, HighScoreService highScoreService, TriviaService triviaService) {
        super(gameMode.getBoard().getWidth() * cellSizeFor(gameMode),
                gameMode.getBoard().getHeight() * cellSizeFor(gameMode) + HUD_HEIGHT);
        this.gameMode = gameMode;
        this.cellSize = cellSizeFor(gameMode);
        this.renderer = new SnakeRenderer(cellSize);
        this.onBack = onBack;
        this.onRetry = onRetry;
        this.window = window;
        this.highScoreService = highScoreService;
        this.triviaService = triviaService;
        currentHighScore = highScoreService.getHighScore(gameMode.getType())
                .orElse(new HighScore("", 0, GameModeType.QUIZ, null)).score();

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
                    Platform.runLater(() -> {
                        askQuestion(quiz);

                        if (gameMode.isQuestionsEmpty()) {
                            QuestionSelectorView questionSelectorView = new QuestionSelectorView(triviaService);
                            questionSelectorView.questionSelectorView(window,gameMode);
                        }
                    });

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

    private void drawBackground() {
        int n = BG_COLORS.length;
        int width = gameMode.getBoard().getWidth();
        int height = gameMode.getBoard().getHeight();

        // Hvid bund, som bliver til stregerne mellem felterne
        gc.setFill(GRID_LINE_COLOR);
        gc.fillRect(0, 0, width * cellSize, height * cellSize);

        double gap = GRID_LINE_WIDTH / 2;   // halv streg på hver side af feltet
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                // (x + 2*y) sørger for at naboer (vandret og lodret) aldrig har samme farve
                gc.setFill(BG_COLORS[(x + 2 * y) % n]);
                gc.fillRect(x * cellSize + gap, y * cellSize + gap,
                        cellSize - GRID_LINE_WIDTH, cellSize - GRID_LINE_WIDTH);
            }
        }
    }

    private void drawHud() {
        gc.setFill(HUD_COLOR);
        gc.fillRect(0, 0, getWidth(), HUD_HEIGHT);

        double iconSize = 36; //Størrelse af ikonet i venstre hjørne
        double iconY = (HUD_HEIGHT - iconSize) / 2;
        gc.drawImage(itemIcon, 10, iconY, iconSize, iconSize);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        gc.setTextBaseline(VPos.CENTER);
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText(String.valueOf(gameMode.getScore()), 10 + iconSize + 8, HUD_HEIGHT / 2.0);

        gc.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Highscore: " + currentHighScore,
                getWidth() - 12, HUD_HEIGHT / 2.0);
        gc.setTextAlign(TextAlignment.LEFT);

        if (gameMode.isGameOver()) {
            highScoreService.saveScore(gameMode.getScore(), gameMode.getType());
            GameOverView gameOverView = new GameOverView(onBack, onRetry, highScoreService);
            gameOverView.gameOverMenu(window);
        }
    }
}
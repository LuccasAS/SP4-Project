package io.github.GUI;

import io.github.logic.Difficulty;
import io.github.logic.GameModeType;
import io.github.logic.QuizMode;
import io.github.model.Category;
import io.github.model.Question;
import io.github.service.HighScoreService;
import io.github.service.TriviaService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class GameModeView extends View {
    private static final double BUTTON_HEIGHT = 60;
    private static final double BUTTON_WIDTH = 145;

    private final Runnable onBack;
    private final TriviaService triviaService;
    private final HighScoreService highScoreService;
    private final QuestionSelectorView questionSelectorView;

    private final ComboBox<GameModeType> gameModeSelector = getGameModes();
    private final ComboBox<Difficulty> difficultySelector = getDifficulties();
    private final ComboBox<Category> categorySelector = getCategories();
    private final Font titleFont = loadCustomFont(48);
    private final Font textFont = loadCustomFont(18);
    private Button returnButton;
    private Button startButton;

    public GameModeView(Runnable onBack, TriviaService triviaService, HighScoreService highScoreService, QuestionSelectorView questionSelectorView) {
        this.onBack = onBack;
        this.triviaService = triviaService;
        this.highScoreService = highScoreService;
        this.questionSelectorView = questionSelectorView;
    }

    public Button getReturnButton() {
        return returnButton;
    }

    public Button getStartButton() {
        return startButton;
    }

    @Override
    public Scene createScene() {
        Label title = new Label("CHOOSE GAMEMODE");
        title.setFont(titleFont);
        title.setTextFill(TEXT_COLOR);

        ArrayList<Label> labels = new ArrayList<>();
        labels.add(new Label("Mode"));
        labels.add(new Label("Difficulty"));
        labels.add(new Label("Category"));

        for (Label l : labels) {
            l.setFont(textFont);
            l.setTextFill(TEXT_COLOR);
        }

        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        startButton = createCustomButton("Start",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        GridPane mainLayout = new GridPane(GRID_HGAP, GRID_VGAP);
        mainLayout.add(title, 1, 0);
        mainLayout.add(labels.get(0), 0, 1);
        mainLayout.add(labels.get(1), 0, 2);
        mainLayout.add(labels.get(2), 0, 3);
        mainLayout.add(gameModeSelector, 1, 1);
        mainLayout.add(difficultySelector, 1, 2);
        mainLayout.add(categorySelector, 1, 3);
        mainLayout.add(startButton, 2, 3);
        mainLayout.add(returnButton, 2, 0);

        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND_COLOR);

        return new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
    }

    private ComboBox<GameModeType> getGameModes() {
        ComboBox<GameModeType> box = new ComboBox<>();
        box.getItems().addAll(GameModeType.values());
        return box;
    }

    private ComboBox<Difficulty> getDifficulties() {
        ComboBox<Difficulty> box = new ComboBox<>();
        box.getItems().addAll(Difficulty.values());
        return box;
    }

    private ComboBox<Category> getCategories() {
        ComboBox<Category> box = new ComboBox<>();
        box.getItems().addAll(Category.values());
        return box;
    }

    private void createGameScene(Stage window, Difficulty difficulty, Category category) {
        List<Question> questions;
        try {
            questions = triviaService.fetchQuestions(20, difficulty.getDifficulty(), category.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        GameView view = new GameView(new QuizMode(30, 15, questions), onBack, () -> gameModeMenu(window), window, highScoreService, questionSelectorView);
        StackPane gameLayout = new StackPane(view);
        // Farven fylder den kant der er tilbage rundt om brættet, så der ikke er et tomt hul
        gameLayout.setBackground(BACKGROUND_COLOR);
        Scene scene = new Scene(gameLayout, SCENE_WIDTH, SCENE_HEIGHT);
        window.setTitle(SceneManager.GAME_NAME);
        window.setScene(scene);
        window.show();
        view.start();
    }

    public void gameModeMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
        getStartButton().setOnAction(e -> {
            Category category = categorySelector.getValue();
            Difficulty difficulty = difficultySelector.getValue();

            createGameScene(window, difficulty, category);
        });
    }
}

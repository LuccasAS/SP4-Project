package io.github.GUI;

import io.github.Launcher;
import io.github.logic.Difficulty;
import io.github.logic.GameModeType;
import io.github.logic.QuizMode;
import io.github.model.Category;
import io.github.model.Question;
import io.github.service.HighScoreService;
import io.github.service.TriviaService;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class GameModeView extends View {
    //TODO: category combobox
    //TODO: start game with selected settings
    private static final double BUTTON_HEIGHT = 60;
    private static final double BUTTON_WIDTH = 145;

    private Runnable onBack;
    private TriviaService triviaService;
    private HighScoreService highScoreService;

    private ComboBox<GameModeType> gameModeSelector = getGameModes();
    private ComboBox<Difficulty> difficultySelector = getDifficulties();
    private ComboBox<Category> categorySelector = getCategories();
    private Scene gameModeScene;
    private Font titleFont = loadCustomFont(48);
    private Font textFont = loadCustomFont(18);
    private Button returnButton;
    private Button startButton;

    public GameModeView(Runnable onBack, TriviaService triviaService, HighScoreService highScoreService) {
        this.onBack = onBack;
        this.triviaService = triviaService;
        this.highScoreService = highScoreService;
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

        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        startButton = createCustomButton("Start",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        HBox topLayout = new HBox(title);
        topLayout.setAlignment(Pos.CENTER);

        GridPane mainLayout = new GridPane(10, 10);
        mainLayout.add(title, 1, 0);
        mainLayout.add(gameModeSelector, 0, 1);
        mainLayout.add(difficultySelector, 0, 2);
        mainLayout.add(categorySelector, 0, 3);
        mainLayout.add(startButton, 2, 2);
        mainLayout.add(returnButton, 2, 1);

        mainLayout.setAlignment(Pos.CENTER);


        mainLayout.setBackground(BACKGROUND);

        gameModeScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return gameModeScene;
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
        GameView view = new GameView(new QuizMode(25, 20, questions), onBack, () -> gameModeMenu(window), window, highScoreService);
        System.out.println(questions);
        Scene scene = new Scene(new StackPane(view), SCENE_WIDTH, SCENE_HEIGHT);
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

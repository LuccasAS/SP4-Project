package io.github.GUI;

import io.github.logic.Difficulty;
import io.github.logic.GameMode;
import io.github.model.Category;
import io.github.model.Question;
import io.github.service.TriviaService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.ArrayList;
import java.util.List;

public class QuestionSelectorView extends View {
    private static final double BUTTON_HEIGHT = 60;
    private static final double BUTTON_WIDTH = 145;

    private final TriviaService triviaService;

    private final ComboBox<Difficulty> difficultySelector = getDifficulties();
    private final ComboBox<Category> categorySelector = getCategories();
    private final Font titleFont = loadCustomFont(48);
    private final Font textFont = loadCustomFont(18);
    private Button startButton;


    public QuestionSelectorView(TriviaService triviaService) {
        this.triviaService = triviaService;
    }

    public Button getStartButton() {
        return startButton;
    }

    public void displayScene(GameMode gameMode) {
        Stage window = new Stage(StageStyle.UNDECORATED);
        window.initModality(Modality.APPLICATION_MODAL);
        Label title = new Label("CHOOSE NEW QUESTIONS");
        title.setFont(titleFont);
        title.setTextFill(TEXT_COLOR);


        ArrayList<Label> labels = new ArrayList<>();
        labels.add(new Label("Difficulty"));
        labels.add(new Label("Category"));

        for (Label l : labels) {
            l.setFont(textFont);
            l.setTextFill(TEXT_COLOR);
        }

        startButton = createCustomButton("Continue",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        GridPane mainLayout = new GridPane(GRID_HGAP, GRID_VGAP);
        mainLayout.add(title, 1, 0);
        mainLayout.add(labels.get(0), 0, 2);
        mainLayout.add(labels.get(1), 0, 3);
        mainLayout.add(difficultySelector, 1, 2);
        mainLayout.add(categorySelector, 1, 3);
        mainLayout.add(startButton, 2, 3);

        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND_COLOR);
        Scene scene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);

        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);
        questionSelectorView(window, gameMode);
        window.showAndWait();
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


    private void questionSelectorView(Stage window, GameMode gameMode) {
        getStartButton().setOnAction(action -> {
            Category category = categorySelector.getValue();
            Difficulty difficulty = difficultySelector.getValue();
            List<Question> questions;
            try {
                questions = triviaService.fetchQuestions(20, difficulty.getDifficulty(), category.getId());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            gameMode.setQuestions(questions);
            window.close();
        });
    }
}

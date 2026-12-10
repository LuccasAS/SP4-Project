package io.github.GUI;

import io.github.logic.Difficulty;
import io.github.logic.GameModeType;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class GameModeView extends View {
    private static final double BUTTON_HEIGHT = 60;
    private static final double BUTTON_WIDTH = 145;

    private Runnable onBack;

    private ComboBox<String> gameModeSelector = getGameModes();
    private ComboBox<String> difficultySelector = getDifficulties();
    private Scene gameModeScene;
    private Font titleFont = loadCustomFont(48);
    private Font textFont = loadCustomFont(18);
    private Button returnButton;
    private Button startButton;

    public GameModeView(Runnable onBack) {
        this.onBack = onBack;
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

        Label selectedMode = new Label(gameModeSelector.getValue());
        Label selectedDifficulty = new Label(difficultySelector.getValue());

        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        startButton = createCustomButton("Start",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        HBox topLayout = new HBox(title);
        topLayout.setAlignment(Pos.CENTER);

        GridPane mainLayout = new GridPane(10,10);
        mainLayout.add(title, 1,0);
        mainLayout.add(gameModeSelector, 0,1);
        mainLayout.add(difficultySelector,0,2);
        mainLayout.add(startButton, 2,2);
        mainLayout.add(returnButton, 2, 1);

        mainLayout.setAlignment(Pos.CENTER);


        mainLayout.setBackground(BACKGROUND);

        gameModeScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return gameModeScene;
    }

    private ComboBox<String> getGameModes(){
        ComboBox<String> box = new ComboBox<>();
        List<String> gameModes = new ArrayList<>();
        for (GameModeType s : GameModeType.values()){
            gameModes.add(s.getName());
        }
        box.getItems().addAll(gameModes);
        return box;
    }

    private ComboBox<String> getDifficulties(){
        ComboBox<String> box = new ComboBox<>();
        List<String> difficulties = new ArrayList<>();
        for (Difficulty s : Difficulty.values()){
            difficulties.add(s.getDifficulty());
        }
        box.getItems().addAll(difficulties);
        return box;
    }

    public void gameModeMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
        getStartButton().setOnAction(e -> {
            //todo: starts game with selected settings
        });
    }
}

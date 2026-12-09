package io.github.GUI;

import io.github.logic.GameMode;
import io.github.logic.GameModeType;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

import java.util.Arrays;

public class GameModeView extends View {
    ComboBox<String> gameModeSelector;
    ComboBox<String> difficultySelector;
    Scene gameModeScene;
    Font titleFont = loadCustomFont(48);
    Font textFont = loadCustomFont(18);

    public GameModeView() {}

    @Override
    public Scene createScene() {
        Label title = new Label("CHOOSE GAMEMODE");
        title.setFont(titleFont);

        gameModeSelector = new ComboBox<>();
        gameModeSelector.getItems().addAll(Arrays.toString(GameModeType.values()));
        difficultySelector.getItems().addAll();

        HBox topLayout = new HBox(title);
        topLayout.setAlignment(Pos.CENTER);

        GridPane centerLayout = new GridPane(10,10);

        BorderPane mainLayout = new BorderPane();
        mainLayout.setCenter(centerLayout);
        mainLayout.setTop(topLayout);

        mainLayout.setBackground(BACKGROUND);

        gameModeScene = new Scene(mainLayout);
        return gameModeScene;
    }
}

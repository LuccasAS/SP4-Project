package io.github.GUI;

import io.github.service.HighScoreService;
import io.github.service.UserService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GameOverView extends View {
    private static final double BUTTON_HEIGHT = 80;
    private static final double BUTTON_WIDTH = 165;

    private final Runnable onBack;
    private final Runnable onRetry;
    private final HighScoreService highScoreService;

    private Button returnButton;
    private Button tryAgainButton;

    public GameOverView(Runnable onBack, Runnable onRetry, HighScoreService highScoreService) {
        this.onBack = onBack;
        this.onRetry = onRetry;
        this.highScoreService = highScoreService;
    }

    public Button getReturnButton() { return returnButton; }

    public Button getTryAgainButton() { return tryAgainButton; }

    @Override
    public Scene createScene() {
        Font font = loadCustomFont(28);
        ImageView gameOverText = createImageView("src/main/resources/UIResources/gameoverresize.png");

        returnButton = createCustomButton("Return", BUTTON_HEIGHT, BUTTON_WIDTH,BUTTONBACKGROUND,font);
        tryAgainButton = createCustomButton("Try Again", BUTTON_HEIGHT, BUTTON_WIDTH,BUTTONBACKGROUND,font);

        //todo: show new high score
        //Label score = new Label();

        GridPane mainLayout = new GridPane(GRID_HGAP, GRID_VGAP);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND_NO_SNAKE);

        mainLayout.add(gameOverText, 1,1);
        mainLayout.add(tryAgainButton, 0,2);
        mainLayout.add(returnButton, 2,2);

        return new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
    }

    public void gameOverMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
        getTryAgainButton().setOnAction(e -> onRetry.run());
    }
}

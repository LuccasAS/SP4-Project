package io.github.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GameOverView extends View {
    //TODO: game is launched again if user chooses to do so with try again button

    private static final double BUTTON_HEIGHT = 80;
    private static final double BUTTON_WIDTH = 165;

    private final Runnable onBack;

    private Button returnButton;
    private Button tryAgainButton;
    private Scene gameOverScene;

    public GameOverView(Runnable onBack) {
        this.onBack = onBack;
    }

    public Button getReturnButton() { return returnButton; }

    public Button getTryAgainButton() { return tryAgainButton; }

    @Override
    public Scene createScene() {
        Font font = loadCustomFont(28);
        ImageView gameOverText = createImageView("src/main/resources/UIResources/game over.png");

        returnButton = createCustomButton("Return", BUTTON_HEIGHT, BUTTON_WIDTH,BUTTONBACKGROUND,font);
        //buttons need action assignment
        tryAgainButton = createCustomButton("Try Again", BUTTON_HEIGHT, BUTTON_WIDTH,BUTTONBACKGROUND,font);


        GridPane mainLayout = new GridPane();
        mainLayout.setHgap(10);
        mainLayout.setVgap(10);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND);

        mainLayout.add(gameOverText, 1,1);
        mainLayout.add(tryAgainButton, 0,2);
        mainLayout.add(returnButton, 2,2);

        gameOverScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return gameOverScene;
    }

    private void gameOverMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
        getTryAgainButton().setOnAction(e -> {
            //run game again
        });
    }
}

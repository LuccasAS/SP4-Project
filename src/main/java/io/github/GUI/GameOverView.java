package io.github.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;

public class GameOverView extends View {
    Scene gameOverScene;

    @Override
    public Scene createScene() {
        Font font = loadCustomFont(28);
        ImageView gameOverText = createImageView("src/main/resources/UIResources/game over.png");

        Button returnButton = createCustomButton("Return", 80, 165,BUTTONBACKGROUND,font);
        //buttons need action assignment
        Button tryAgainButton = createCustomButton("Try Again", 80, 165,BUTTONBACKGROUND,font);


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
}

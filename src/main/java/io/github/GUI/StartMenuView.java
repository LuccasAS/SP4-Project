package io.github.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.util.ArrayList;
import java.util.List;

import static io.github.GUI.SceneManager.GAME_NAME;


public class StartMenuView extends View{
    private static final int BUTTON_HEIGHT = 160;
    private static final int BUTTON_WIDTH = 330;


    @Override
    public Scene createScene() {
        // todo: create buttons for main menu items, title label, username label, right column if teacher?
        // todo: pull from enum
        Font font = loadCustomFont(24);
        Label title = new Label(GAME_NAME);
        title.setFont(font);

        List<Button> buttons = new ArrayList<>();
        for (StartMenuOptions s : StartMenuOptions.values()){
            Button b = createCustomButton(s.getText(), BUTTON_HEIGHT, BUTTON_WIDTH,
                    createButtonBackground(BUTTON_PICTURE_GENERAL),
                    font);
            buttons.add(b);
        }
        buttons.get(0).setOnAction(e-> System.out.println("Button clicked"));

        //buttons layout center
        VBox centerLayout = new VBox(10);
        centerLayout.getChildren().addAll(buttons);
        centerLayout.setAlignment(Pos.BASELINE_CENTER);

        //title Layout
        HBox topLayout = new HBox(title);
        topLayout.setAlignment(Pos.BASELINE_CENTER);

        //main layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setCenter(centerLayout);
        mainLayout.setTop(topLayout);


        return new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
    }
}

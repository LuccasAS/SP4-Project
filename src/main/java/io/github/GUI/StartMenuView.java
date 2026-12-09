package io.github.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

import java.util.ArrayList;
import java.util.List;

import static io.github.GUI.SceneManager.GAME_NAME;


public class StartMenuView extends View{
    private static final int BUTTON_HEIGHT = 160;
    private static final int BUTTON_WIDTH = 330;
    private static final int VBOX_SPACING = 10;

    private List<Button> buttons;
    private Font font = loadCustomFont(52);
    private Scene mainMenuScene;

    public StartMenuView() {

    }

    public List<Button> getButtons() {
        return buttons;
    }

    @Override
    public Scene createScene() {
        // todo: create buttons for main menu items, title label, username label, right column if teacher?
        // todo: pull from enum
        Label title = new Label(GAME_NAME);
        title.setFont(font);

        buttons = createButtons();

        //buttons layout center
        VBox centerLayout = new VBox(VBOX_SPACING);
        centerLayout.getChildren().addAll(buttons);
        centerLayout.setAlignment(Pos.CENTER);

        //title Layout
        HBox topLayout = new HBox(title);
        topLayout.setAlignment(Pos.BOTTOM_CENTER);

        //main layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setCenter(centerLayout);
        mainLayout.setTop(topLayout);
        mainLayout.setBackground(BACKGROUND);

        mainMenuScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return mainMenuScene;
    }

    private List<Button> createButtons(){
        List<Button> buttons = new ArrayList<>();
        Background buttonBackground = createButtonBackground(BUTTON_PICTURE_GENERAL);
        for (StartMenuOptions s : StartMenuOptions.values()){
            Button b = createCustomButton(s.getText(), BUTTON_HEIGHT,BUTTON_WIDTH, buttonBackground,font);
            buttons.add(b);
        }
        return buttons;
    }
}

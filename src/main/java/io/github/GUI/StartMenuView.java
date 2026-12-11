package io.github.GUI;

import io.github.service.UserService;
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
    private static final int BUTTON_HEIGHT = 80;
    private static final int BUTTON_WIDTH = 165;
    private static final int VBOX_SPACING = 10;

    private List<Button> buttons;
    private Button manageQuestionsButton;
    private final Font titleFont = loadCustomFont(48);
    private final Font buttonFont = loadCustomFont(32);
    private Scene mainMenuScene;

    private final UserService userService;

    public StartMenuView(UserService userService) {
        this.userService = userService;
    }

    public List<Button> getButtons() { return buttons; }

    public Button getManageQuestionsButton() { return manageQuestionsButton; }

    @Override
    public Scene createScene() {
        Label title = new Label(GAME_NAME);
        title.setFont(titleFont);
        Label user = new Label("Not Logged In");

        if (userService.isLoggedIn()) {
            user = new Label(userService.getCurrentUser().username());
        }

        buttons = createButtons();
        manageQuestionsButton = createCustomButton("Questions\nManagement",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, buttonFont);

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

        //right layout (username)
        VBox rightLayout = new VBox(user);
        rightLayout.setAlignment(Pos.TOP_CENTER);
        if (userService.isLoggedIn()){
            mainLayout.setRight(rightLayout);
        }

        //left layout (if teacher)
        VBox leftLayout = new VBox(manageQuestionsButton);
        leftLayout.setAlignment(Pos.TOP_CENTER);
        if (userService.isLoggedIn() && userService.getCurrentUser().isTeacher()){
            mainLayout.setLeft(leftLayout);
        }

        mainMenuScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return mainMenuScene;
    }

    private List<Button> createButtons(){
        List<Button> buttons = new ArrayList<>();
        for (StartMenuOptions s : StartMenuOptions.values()){
            Button b = createCustomButton(s.getText(),
                    BUTTON_HEIGHT,BUTTON_WIDTH, BUTTONBACKGROUND, buttonFont);
            buttons.add(b);
        }
        return buttons;
    }
}

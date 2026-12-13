package io.github.GUI;

import io.github.service.UserService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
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
    private final Font buttonFont = loadCustomFont(24);
    private final Font textFont = loadCustomFont(30);

    private final UserService userService;

    public StartMenuView(UserService userService) {
        this.userService = userService;
    }

    public List<Button> getButtons() { return buttons; }

    public Button getManageQuestionsButton() { return manageQuestionsButton; }

    @Override
    public Scene createScene() {
        ImageView title = createImageView(TITLE_IMAGE);
        Label user = new Label("Not Logged In");
        user.setFont(textFont);
        user.setTextFill(TEXT_COLOR);

        if (userService.isLoggedIn()) {
            user = new Label(userService.getCurrentUser().username());
            user.setFont(textFont);
            user.setTextFill(TEXT_COLOR);
        }

        buttons = createButtons();
        manageQuestionsButton = createCustomButton("Questions\nManagement",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, buttonFont);

        GridPane topLayout = new GridPane(GRID_HGAP, GRID_VGAP);
        topLayout.add(title, 1,0);
        topLayout.add(user, 2, 0);
        if (userService.isLoggedIn() && userService.getCurrentUser().isTeacher()){
            topLayout.add(manageQuestionsButton, 0, 0);
        }
        topLayout.setAlignment(Pos.CENTER);

        VBox buttonLayout = new VBox(VBOX_SPACING);
        buttonLayout.getChildren().addAll(buttons);
        buttonLayout.setAlignment(Pos.TOP_CENTER);

        BorderPane mainLayout = new BorderPane();
        mainLayout.setTop(topLayout);
        mainLayout.setCenter(buttonLayout);

        mainLayout.setBackground(BACKGROUND);

        return new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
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

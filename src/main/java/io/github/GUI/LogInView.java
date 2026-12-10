package io.github.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;

public class LogInView extends View {
    private static final int BUTTON_HEIGHT = 60;
    private static final int BUTTON_WIDTH = 145;

    private Font titleFont = loadCustomFont(52);
    private Font textFont = loadCustomFont(18);
    private TextField userNameField;
    private TextField passwordField;
    private Button returnButton;
    private Button useCredentialsButton;
    private Scene logInScene;

    public LogInView() {}

    public TextField getUserNameField() {
        return userNameField;
    }

    public TextField getPasswordField() {
        return passwordField;
    }

    public Button getReturnButton() {
        return returnButton;
    }

    public Button getUseCredentialsButton() {
        return useCredentialsButton;
    }

    @Override
    public Scene createScene() {

        Label title = new Label("Log In");
        Label username = new Label("Username");
        Label password = new Label("Password");
        title.setFont(titleFont);
        username.setFont(textFont);
        password.setFont(textFont);

        userNameField = new TextField();
        passwordField = new TextField();

        useCredentialsButton = createCustomButton("Log In",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        GridPane mainLayout = new GridPane(GRID_HGAP,GRID_VGAP);
        mainLayout.add(title, 1,0);
        mainLayout.add(username, 0,1);
        mainLayout.add(password, 0,2);
        mainLayout.add(userNameField,1,1);
        mainLayout.add(passwordField,1,2);
        mainLayout.add(useCredentialsButton, 2, 2);
        mainLayout.add(returnButton,2,0);

        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND);

        logInScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return logInScene;
    }
}

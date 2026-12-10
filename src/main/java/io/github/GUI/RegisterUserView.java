package io.github.GUI;

import io.github.service.UserService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class RegisterUserView extends View{
    private static final int BUTTON_HEIGHT = 60;
    private static final int BUTTON_WIDTH = 145;

    private final UserService userService;
    private final Runnable onBack;

    private Font titleFont = loadCustomFont(52);
    private Font textFont = loadCustomFont(18);
    private TextField userNameField;
    private TextField passwordField;
    private TextField repeatPasswordField;
    private Button returnButton;
    private Button registerButton;
    private Scene registerUserScene;

    public RegisterUserView(UserService userService, Runnable onBack) {
        this.userService = userService;
        this.onBack = onBack;
    }

    public TextField getUserNameField() {
        return userNameField;
    }

    public TextField getPasswordField() {
        return passwordField;
    }

    public TextField getRepeatPasswordField() {
        return repeatPasswordField;
    }

    public Button getReturnButton() {
        return returnButton;
    }

    public Button getRegisterButton() {
        return registerButton;
    }

    @Override
    public Scene createScene() {

        Label title = new Label("Register User");
        Label username = new Label("Username");
        Label password = new Label("Password");
        title.setFont(titleFont);
        username.setFont(textFont);
        password.setFont(textFont);

        userNameField = new TextField();
        passwordField = new TextField();
        repeatPasswordField = new TextField();

        registerButton = createCustomButton("Register",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        GridPane mainLayout = new GridPane(GRID_HGAP, GRID_VGAP);
        mainLayout.add(title, 1, 0);
        mainLayout.add(username, 0, 1);
        mainLayout.add(password, 0, 2);
        mainLayout.add(userNameField, 1, 1);
        mainLayout.add(passwordField, 1, 2);
        mainLayout.add(repeatPasswordField, 1,3);
        mainLayout.add(registerButton, 2, 2);
        mainLayout.add(returnButton, 2, 0);

        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND);

        registerUserScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return registerUserScene;
    }

    public void registerUserMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
        getRegisterButton().setOnAction(e -> {
            //check entered credentials (username, password)
            String username = getUserNameField().getText();
            String password = getPasswordField().getText();
            String repeatPassword = getRepeatPasswordField().getText();


            if (userService.register(username, password, repeatPassword).isSuccess()){
                //todo: tell user that they are registered, return to log in menu
            } else {
                //todo: try again, call view again or smt
            }
        });
    }
}

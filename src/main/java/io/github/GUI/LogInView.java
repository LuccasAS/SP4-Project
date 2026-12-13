package io.github.GUI;

import io.github.model.AuthResult;
import io.github.service.UserService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Popup;
import javafx.stage.Stage;

import java.util.ArrayList;

public class LogInView extends View {
    private static final int BUTTON_HEIGHT = 60;
    private static final int BUTTON_WIDTH = 145;

    private final UserService userService;
    private final Runnable onBack;
    private final Runnable onNewUser;

    private final Font titleFont = loadCustomFont(52);
    private final Font textFont = loadCustomFont(18);
    private TextField userNameField;
    private TextField passwordField;
    private Button returnButton;
    private Button logInButton;
    private Button registerUserButton;
    private Label showMessage;
    private Scene logInScene;

    public LogInView(UserService userService, Runnable onBack, Runnable onNewUser) {
        this.userService = userService;
        this.onBack = onBack;
        this.onNewUser = onNewUser;
    }

    public TextField getUserNameField() { return userNameField; }

    public TextField getPasswordField() { return passwordField; }

    public Button getReturnButton() { return returnButton; }

    public Button getLogInButton() { return logInButton; }

    public Button getRegisterUserButton() { return registerUserButton; }

    @Override
    public Scene createScene() {
        ArrayList<Label> labels = new ArrayList<>();

        labels.add(new Label("Log In        "));
        labels.add(new Label("Username"));
        labels.add(new Label("Password"));
        showMessage = new Label("");

        for (Label l : labels){
            l.setFont(textFont);
            l.setTextFill(TEXT_COLOR);
        }
        labels.getFirst().setFont(titleFont);
        showMessage.setFont(textFont);

        userNameField = new TextField();
        passwordField = new TextField();

        logInButton = createCustomButton("Log In",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        registerUserButton= createCustomButton("Register",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        GridPane mainLayout = new GridPane(GRID_HGAP, GRID_VGAP);
        mainLayout.add(labels.get(0), 1, 0);
        mainLayout.add(labels.get(1), 0, 1);
        mainLayout.add(labels.get(2), 0, 2);
        mainLayout.add(userNameField, 1, 1);
        mainLayout.add(passwordField, 1, 2);
        mainLayout.add(logInButton, 1, 3);
        mainLayout.add(returnButton, 2, 0);
        mainLayout.add(registerUserButton, 2,3);

        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND_COLOR);

        logInScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return logInScene;
    }

    public void loginMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
        getRegisterUserButton().setOnAction(e-> onNewUser.run());
        getLogInButton().setOnAction(e -> {
            //check entered credentials (username, password)
            String username = getUserNameField().getText();
            String password = getPasswordField().getText();

            AuthResult result = userService.login(username, password);
            showMessage = new Label(result.getMessage());
            showMessage.setFont(textFont);
            showMessage.setTextFill(TEXT_COLOR);
            Button okButton = createCustomButton("OK", 60, 145, BUTTONBACKGROUND, textFont);

            Popup loginStatus = new Popup();
            loginStatus.setX(400);
            loginStatus.setY(250);
            VBox layout = new VBox(showMessage, okButton);
            loginStatus.getContent().add(layout);

            okButton.setOnAction(f-> loginStatus.hide());

            if (!result.isSuccess()){
                loginStatus.show(window);
            } else {
                loginStatus.show(window);
                onBack.run();
            }
        });
    }

}

package io.github.GUI;

import io.github.model.AuthResult;
import io.github.service.UserService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Popup;
import javafx.stage.Stage;

import java.util.ArrayList;

public class RegisterUserView extends View{
    //todo: add isTeacher
    private static final int BUTTON_HEIGHT = 60;
    private static final int BUTTON_WIDTH = 145;

    private final UserService userService;
    private final Runnable onBack;
    private final Runnable onSuccess;

    private final Font titleFont = loadCustomFont(52);
    private final Font textFont = loadCustomFont(18);
    private TextField userNameField;
    private TextField passwordField;
    private TextField repeatPasswordField;
    private Label showMessage;
    private Button returnButton;
    private Button registerButton;
    private CheckBox isTeacherBox;

    public RegisterUserView(UserService userService, Runnable onBack, Runnable onSuccess) {
        this.userService = userService;
        this.onBack = onBack;
        this.onSuccess = onSuccess;
    }

    public TextField getUserNameField() { return userNameField;}

    public TextField getPasswordField() { return passwordField;}

    public TextField getRepeatPasswordField() { return repeatPasswordField;}

    public CheckBox getIsTeacherBox() { return isTeacherBox;}

    public Button getReturnButton() { return returnButton;}

    public Button getRegisterButton() { return registerButton;}

    @Override
    public Scene createScene() {
        ArrayList<Label> labels = new ArrayList<>();

        labels.add(new Label("Register User  "));
        labels.add(new Label("Username"));
        labels.add(new Label("Password"));
        labels.add(new Label("Repeat Password"));
        labels.add(new Label("Is a teacher"));
        showMessage = new Label("");

        for (Label l : labels){
            l.setFont(textFont);
            l.setTextFill(TEXT_COLOR);
        }
        labels.getFirst().setFont(titleFont);

        userNameField = new TextField();
        passwordField = new TextField();
        repeatPasswordField = new TextField();
        isTeacherBox = new CheckBox();

        registerButton = createCustomButton("Register",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        GridPane mainLayout = new GridPane(GRID_HGAP, GRID_VGAP);
        mainLayout.add(labels.get(0), 1, 0);
        mainLayout.add(labels.get(1), 0, 1);
        mainLayout.add(labels.get(2), 0, 2);
        mainLayout.add(labels.get(3), 0,3);
        mainLayout.add(labels.get(4),0,4);
        mainLayout.add(userNameField, 1, 1);
        mainLayout.add(passwordField, 1, 2);
        mainLayout.add(repeatPasswordField, 1,3);
        mainLayout.add(isTeacherBox, 1, 4);
        mainLayout.add(registerButton, 2, 3);
        mainLayout.add(returnButton, 2, 0);

        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setBackground(BACKGROUND_COLOR);

        return new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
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
            boolean isATeacher = getIsTeacherBox().isSelected();

            AuthResult result = userService.register(username, password, repeatPassword, isATeacher);
            showMessage = new Label(result.getMessage());
            showMessage.setFont(textFont);
            showMessage.setTextFill(TEXT_COLOR);
            Button okButton = createCustomButton("OK", 60, 145, BUTTONBACKGROUND, textFont);
            Popup registrationStatus = new Popup();
            registrationStatus.setX(400);
            registrationStatus.setY(250);
            VBox layout = new VBox(showMessage,okButton);
            registrationStatus.getContent().add(layout);

            okButton.setOnAction(f-> registrationStatus.hide());

            if (!result.isSuccess()){
                registrationStatus.show(window);
            } else {
                registrationStatus.show(window);
                onSuccess.run();
            }
        });
    }
}

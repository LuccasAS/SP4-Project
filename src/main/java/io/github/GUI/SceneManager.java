package io.github.GUI;

import io.github.Launcher;
import io.github.service.UserService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.util.List;

public class SceneManager extends Application {
    public static final String GAME_NAME = "QUIZZICAL SNAKES";

    //gameviews
    private final StartMenuView startMenuView = new StartMenuView();
    private HighScoreView highScoreView;
    private GameOverView gameOverView;
    private GameModeView gameModeView;
    private Launcher gameLauncher;
    private LogInView loginMenu;
    private RegisterUserView registerUserView;

    private final UserService userService;

    public SceneManager(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void start(Stage window) {
        startMenu(window);
    }

    private void startMenu(Stage window) {
        Scene scene = startMenuView.createScene();
        window.setScene(scene);
        window.setTitle(GAME_NAME);


        loginMenu = new LogInView(userService,
                () -> startMenu(window), () -> registerUserView.registerUserMenu(window));
        highScoreView = new HighScoreView(() -> startMenu(window));
        gameModeView = new GameModeView(() -> startMenu(window));
        registerUserView = new RegisterUserView(userService,
                ()-> startMenu(window), ()-> loginMenu.loginMenu(window));

        List<Button> buttons = startMenuView.getButtons();
        buttons.get(0).setOnAction(e -> gameModeView.gameModeMenu(window));
        buttons.get(1).setOnAction(e -> highScoreView.highScoreMenu(window));
        buttons.get(2).setOnAction(e -> loginMenu.loginMenu(window));
        buttons.get(3).setOnAction(e -> window.close());

        window.show();
    }

}

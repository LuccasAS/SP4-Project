package io.github.GUI;

import io.github.service.HighScoreService;
import io.github.service.TriviaService;
import io.github.service.UserService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.util.List;

public class SceneManager extends Application {
    public static final String GAME_NAME = "QUIZZICAL SNAKES";

    private final UserService userService;
    private final TriviaService triviaService;
    private final HighScoreService highScoreService;

    //gameviews
    private final StartMenuView startMenuView;
    private HighScoreView highScoreView;
    private GameModeView gameModeView;
    private LogInView logInView;
    private RegisterUserView registerUserView;
    private QuestionManagementView questionManagementView;
    private QuestionSelectorView questionSelectorView;

    public SceneManager(UserService userService, TriviaService triviaService, HighScoreService highScoreService) {
        this.userService = userService;
        this.triviaService = triviaService;
        this.highScoreService = highScoreService;
        startMenuView = new StartMenuView(this.userService);
    }

    @Override
    public void start(Stage window) {
        startMenu(window);
    }

    private void startMenu(Stage window) {
        Scene scene = startMenuView.createScene();
        window.setScene(scene);
        window.setTitle(GAME_NAME);
        // Størrelsen udregnes ud fra skærmen ved start, så vinduet må ikke kunne ændres bagefter
        window.setResizable(false);

        logInView = new LogInView(userService,
                () -> startMenu(window), () -> registerUserView.registerUserMenu(window));
        highScoreView = new HighScoreView(() -> startMenu(window), highScoreService);
        questionSelectorView = new QuestionSelectorView(triviaService);
        gameModeView = new GameModeView(() -> startMenu(window), triviaService, highScoreService,questionSelectorView);
        registerUserView = new RegisterUserView(userService,
                ()-> startMenu(window), ()-> logInView.loginMenu(window));
        questionManagementView = new QuestionManagementView(()->startMenu(window));

        List<Button> buttons = startMenuView.getButtons();
        buttons.get(0).setOnAction(e -> gameModeView.gameModeMenu(window));
        buttons.get(1).setOnAction(e -> highScoreView.highScoreMenu(window));
        buttons.get(2).setOnAction(e -> logInView.loginMenu(window));
        buttons.get(3).setOnAction(e -> window.close());

        startMenuView.getManageQuestionsButton().setOnAction(e-> questionManagementView.createScene());

        window.show();
    }

}

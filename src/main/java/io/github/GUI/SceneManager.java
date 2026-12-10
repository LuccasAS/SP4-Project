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
    StartMenuView startMenuView = new StartMenuView();
    HighScoreView highScoreView = new HighScoreView();
    GameOverView gameOverView = new GameOverView();
    GameModeView gameModeView = new GameModeView();
    LogInView logInView = new LogInView();
    Launcher gameLauncher = new Launcher();

    //UserService userService = new UserService()
    public static Scene currentScene;

    public SceneManager() {
    }

    public static void setCurrentScene(Scene scene) {
        currentScene = scene;
    }

    public void setScene(Scene scene, Stage window){
        setCurrentScene(scene);
        window.setScene(currentScene);
        window.setTitle(GAME_NAME);
        //window.setFullScreen(true);
    }

    @Override
    public void start(Stage window) throws Exception {
        startMenu(window);
    }

    private void startMenu(Stage window) {
        Scene scene = startMenuView.createScene();
        setScene(scene, window);


        List<Button> buttons = startMenuView.getButtons();
        buttons.get(0).setOnAction(e->{
            gameModeMenu(window);
        });
        buttons.get(1).setOnAction(e->{
            highScoreMenu(window);
        });
        buttons.get(2).setOnAction(e->{
            //show loginView
            loginMenu(window);
        });
        buttons.get(3).setOnAction(e->{
            //close game
            window.close();
        });
        window.show();
    }

    private void gameOverMenu(Stage window){
        Scene scene = gameOverView.createScene();
        setScene(scene, window);

        gameOverView.getReturnButton().setOnAction(e->{
            startMenu(window);
        });
        gameOverView.getTryAgainButton().setOnAction(e->{
            //run game again
        });
    }

    private void highScoreMenu(Stage window){
        Scene scene = highScoreView.createScene();
        setScene(scene, window);

        highScoreView.getReturnButton().setOnAction(e->startMenu(window));
    }

    private void loginMenu(Stage window){
        Scene scene = logInView.createScene();
        setScene(scene, window);

        logInView.getReturnButton().setOnAction(e->startMenu(window));
        logInView.getUseCredentialsButton().setOnAction(e->{
            //check entered credentials (username, password)
            String username = logInView.getUserNameField().getText();
            String password = logInView.getPasswordField().getText();

        });
    }

    private void gameModeMenu(Stage window){
        Scene scene = gameModeView.createScene();
        setScene(scene, window);

        gameModeView.getReturnButton().setOnAction(e->{
            startMenu(window);
        });
        gameModeView.getStartButton().setOnAction(e->{
            //todo: starts game with selected settings
        });
    }

}

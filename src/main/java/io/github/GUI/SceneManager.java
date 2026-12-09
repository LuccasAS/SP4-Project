package io.github.GUI;

import io.github.Launcher;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.util.List;

public class SceneManager extends Application {
    public static final String GAME_NAME = "QUIZZICAL SNAKES";
    StartMenuView startMenuView = new StartMenuView();
    HighScoreView highScoreView = new HighScoreView();
    GameOverView gameOverView = new GameOverView();
    GameModeView gameModeView = new GameModeView();
    LogInView logInView = new LogInView();
    Launcher gameLauncher = new Launcher();
    public static Scene currentScene;

    public SceneManager() {
    }

    public static void setCurrentScene(Scene scene) {
        currentScene = scene;
    }

    @Override
    public void start(Stage window) throws Exception {
        startMenu(window);
    }

    private void startMenu(Stage window) {
        Scene scene = startMenuView.createScene();
        setCurrentScene(scene);
        window.setScene(currentScene);
        window.setTitle(GAME_NAME);

        List<Button> buttons = startMenuView.getButtons();
        buttons.get(0).setOnAction(e->{
            //gamemode selection
        });
        buttons.get(1).setOnAction(e->{
            highScoreMenu(window);
        });
        buttons.get(2).setOnAction(e->{
            //show loginView
        });
        buttons.get(3).setOnAction(e->{
            //close game
            window.close();
        });
        window.show();
    }

    private void gameOverMenu(Stage window){
        Scene scene = gameOverView.createScene();
        setCurrentScene(scene);
        window.setScene(currentScene);
        window.setTitle(GAME_NAME);

        gameOverView.getReturnButton().setOnAction(e->{
            startMenu(window);
        });
        gameOverView.getTryAgainButton().setOnAction(e->{
            //run game again
        });
    }

    private void highScoreMenu(Stage window){
        Scene scene = highScoreView.createScene();
        setCurrentScene(scene);
        window.setScene(currentScene);
        window.setTitle(GAME_NAME);

        highScoreView.getReturnButton().setOnAction(e->{
            startMenu(window);
        });
    }

    private void loginMenu(Stage window){
        Scene scene = logInView.createScene();
        setCurrentScene(scene);
        window.setScene(currentScene);
        window.setTitle(GAME_NAME);

    }

    private void gameModeMenu(Stage window){
        Scene scene = gameModeView.createScene();
        setCurrentScene(scene);
        window.setScene(currentScene);
        window.setTitle(GAME_NAME);


    }

}

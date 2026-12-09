package io.github.GUI;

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
    public static Scene currentScene;

    public SceneManager() {
    }

    public static void setCurrentScene(Scene scene) {
        currentScene = scene;
    }

    @Override
    public void start(Stage window) throws Exception {
        //test
        setCurrentScene(startMenuView.createScene());

        //todo: all buttons are assigned here, buttons are made class variables?


        /*ArrayList<String> test = new ArrayList<>();
        test.add("bshfgdsjka");
        test.add("sjhdgjh");
        test.add("another one?");
        QuestionView.display("BHFBDH", "Bo", "JSDGKAS", test);*/


        window.setScene(currentScene);
        window.setTitle(GAME_NAME);
        window.show();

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
            //leaderboard
        });
        buttons.get(2).setOnAction(e->{
            //show highscoreview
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
}

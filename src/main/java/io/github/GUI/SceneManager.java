package io.github.GUI;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;

public class SceneManager extends Application {
    public static final String GAME_NAME = "QUIZZICAL SNAKES";
    View startMenuView = new MenuView();
    View highScoreView = new HighScoreView();
    View gameOverView = new GameOverView();
    View gameModeView = new GameModeView();
    public static Scene currentScene;

    public SceneManager() {
    }

    public static void setCurrentScene(Scene scene){
        currentScene = scene;
    }

    @Override
    public void start(Stage window) throws Exception {
        //test
        //setCurrentScene(startMenuView.createScene());

        //todo: all buttons are assigned here, buttons are made class variables?

        ArrayList<String> test = new ArrayList<>();
        test.add("bshfgdsjka");
        test.add("sjhdgjh");
        test.add("another one?");
        QuestionView.display("BHFBDH", "Bo", "JSDGKAS", test);

        window.setScene(currentScene);
        window.setTitle(GAME_NAME);
        window.show();

    }
}

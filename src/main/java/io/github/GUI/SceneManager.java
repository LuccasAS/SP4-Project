package io.github.GUI;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager extends Application {
    public static final String GAME_NAME = "QUIZZICAL SNAKES";
    View startMenu = new MenuView();
    public static Scene currentScene;

    public SceneManager() {
    }

    public static void setCurrentScene(Scene scene){
        currentScene = scene;
    }

    @Override
    public void start(Stage window) throws Exception {
        setCurrentScene(startMenu.createScene());

        window.setScene(currentScene);
        window.setTitle(GAME_NAME);
        window.show();

    }
}

package io.github.GUI;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class QuestionManagementView extends View{
    //TODO: make layouts, objects

    private static final double BUTTON_HEIGHT = 80;
    private static final double BUTTON_WIDTH = 165;

    private final Runnable onBack;

    private Scene questionManagementScene;

    public QuestionManagementView(Runnable onBack) {
        this.onBack = onBack;
    }


    @Override
    public Scene createScene() {


        return questionManagementScene;
    }

    public void setQuestionManagementMenu(Stage window){
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);


    }
}

package io.github.GUI;

import javafx.scene.Scene;

public class QuestionManagementView extends View{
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
}

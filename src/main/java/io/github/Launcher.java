package io.github;

import io.github.logic.QuizMode;
import io.github.GUI.GameView;
import io.github.model.Question;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Launcher {

    public void createScene(Stage window) {
        ArrayList<Question> questions = new ArrayList<>();
            /*questions.add(new Question("Hvad er 2 + 2?", "4"));
            questions.add(new Question("Hvilket år sluttede 2. verdenskrig?", "1945"));
            questions.add(new Question("Hvad er 10 * 10?", "100"));*/

        GameView view = new GameView(new QuizMode(50, 30, questions));
        window.setScene(new Scene(new Group(view)));
        window.setTitle("Snake");
        window.show();
        view.start();
    }
}

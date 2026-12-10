package io.github.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.ArrayList;
import java.util.List;

public class QuestionView extends View{
    //TODO: questionView is displayed when snake eats fruit

    private static final double BUTTON_HEIGHT = 80;
    private static final double BUTTON_WIDTH = 165;

    private List<Button> answerButtons;
    private final Font titleFont = loadCustomFont(24);
    private final Font textFont = loadCustomFont(16);

    public QuestionView() {
    }

    public List<Button> getAnswerButtons() { return answerButtons; }

    //displays pop-up window for question
    public void display (String title, String category ,String question, List<String> allAnswers){
        Stage window = new Stage(StageStyle.UNDECORATED);

        //vindue skal håndteres før man kan gå tilbage til forrige vindue
        window.initModality(Modality.APPLICATION_MODAL);

        window.setTitle(title);
        window.setMinWidth(250);

        Label categoryText = new Label(category);
        categoryText.setFont(textFont);

        Label questionText = new Label(question);
        questionText.setFont(titleFont);

        answerButtons = createButtons(allAnswers);

        VBox layout = new VBox(10);
        layout.getChildren().addAll(categoryText, questionText);
        for (Button b : answerButtons){
            layout.getChildren().add(b);
        }
        layout.setAlignment(Pos.CENTER);
        layout.setBackground(BACKGROUND);

        Scene scene = new Scene(layout);

        window.setScene(scene);
        window.showAndWait(); //blokerer brugerinput før questionBox er lukket
    }

    private List<Button> createButtons(List<String> allAnswers){
        List<Button> answerButtons = new ArrayList<>();

        for (String answer : allAnswers) {
            Button a = createCustomButton(answer, BUTTON_HEIGHT, BUTTON_WIDTH,
                    createButtonBackground(BUTTON_PICTURE_GENERAL),
                    textFont);
            answerButtons.add(a);
        }

        return answerButtons;
    }

}

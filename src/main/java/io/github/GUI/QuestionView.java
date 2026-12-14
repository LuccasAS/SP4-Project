package io.github.GUI;

import io.github.logic.QuizMode;
import io.github.model.Question;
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
    private static final double BUTTON_HEIGHT = 80;
    private static final double BUTTON_WIDTH = 165;
    private static final int ANSWER_WIDTH = 15;

    private List<Button> answerButtons;
    private final Font titleFont = loadCustomFont(24);
    private final Font textFont = loadCustomFont(14);

    private final QuizMode quiz;

    public QuestionView(QuizMode quiz) {
        this.quiz = quiz;
    }

    public List<Button> getAnswerButtons() { return answerButtons; }

    //displays pop-up window for question
    public void display (){
        Stage window = new Stage(StageStyle.UNDECORATED);
        Question question = quiz.getPendingQuestion();
        //vindue skal håndteres før man kan gå tilbage til forrige vindue
        window.initModality(Modality.APPLICATION_MODAL);

        window.setMinWidth(250);

        Label categoryText = new Label(question.category);
        categoryText.setFont(textFont);
        categoryText.setTextFill(TEXT_COLOR);

        Label questionText = new Label(question.question);
        questionText.setFont(titleFont);
        categoryText.setTextFill(TEXT_COLOR);

        answerButtons = createButtons(question.getAllAnswers(), window);

        VBox layout = new VBox(10);
        layout.getChildren().addAll(categoryText, questionText);
        for (Button b : answerButtons){
            layout.getChildren().add(b);
        }
        layout.setAlignment(Pos.CENTER);
        layout.setBackground(BACKGROUND_COLOR);

        Scene scene = new Scene(layout);

        window.setScene(scene);
        window.showAndWait(); //blokerer brugerinput før questionBox er lukket
    }

    private List<Button> createButtons(List<String> allAnswers, Stage window){
        List<Button> answerButtons = new ArrayList<>();

        for (String answer : allAnswers) {
            Button button = createCustomButton(formatAnswer(answer), BUTTON_HEIGHT, BUTTON_WIDTH,
                    createBackground(BUTTON_PICTURE_GENERAL),
                    textFont);
            answerButtons.add(button);
            button.setOnAction(e->{
                quiz.answer(answer);
                window.close();
            });
        }
        return answerButtons;
    }

    private String formatAnswer(String answer){
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < answer.length(); i++){
            if (i > 0 && i % QuestionView.ANSWER_WIDTH == 0){
                result.append(System.lineSeparator());
            }
            result.append(answer.charAt(i));
        }

        return result.toString();
    }

}

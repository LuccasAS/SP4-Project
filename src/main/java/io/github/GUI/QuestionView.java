package io.github.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class QuestionView extends View{
    private static final double BUTTON_HEIGHT = 80;
    private static final double BUTTON_WIDTH = 165;

    //displays pop-up window for question
    public static void display (String title, String category ,String question, List<String> allAnswers){
        Stage window = new Stage();

        //vindue skal håndteres før man kan gå tilbage til forrige vindue
        window.initModality(Modality.APPLICATION_MODAL);

        window.setTitle(title);
        window.setMinWidth(250);

        Font font = loadCustomFont(24);

        Label categoryText = new Label(category);
        categoryText.setFont(font);

        Label questionText = new Label(question);
        questionText.setFont(font);

        List<Button> buttons = new ArrayList<>();

        for (String answer : allAnswers) {
            Button a = createCustomButton(answer, BUTTON_HEIGHT, BUTTON_WIDTH,
                    createButtonBackground(BUTTON_PICTURE_GENERAL),
                    font);
            buttons.add(a);
        }

        VBox layout = new VBox(10);
        layout.getChildren().addAll(categoryText, questionText);
        for (Button b : buttons){
            layout.getChildren().add(b);
        }
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout);

        window.setScene(scene);
        window.showAndWait(); //blokerer brugerinput før questionBox er lukket
    }

}

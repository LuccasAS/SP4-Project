package io.github.GUI;

import io.github.datatypes.HighScore;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;

public class HighScoreView extends View {
    TableView<HighScore> quizTable;
    private Scene highScoreScene;

    //todo: finish with tableview
    @Override
    public Scene createScene() {

        quizTable = new TableView<>();

        Font titleFont = loadCustomFont(52);
        Font textFont = loadCustomFont(24);
        Label title = new Label();
        title.setFont(titleFont);

        Button returnButton = createCustomButton("Return to Menu", 130, 300,
                createButtonBackground(BUTTON_PICTURE_GENERAL), textFont);
        //todo: set button action: return to startMenuView

        BorderPane mainLayout = new BorderPane();
        mainLayout.setLeft(quizTable);
        mainLayout.setBackground(BACKGROUND);
        mainLayout.setTop(title);
        mainLayout.setRight(returnButton);

        highScoreScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return highScoreScene;
    }

    public TableView<HighScore> createTableView(){
        //creates columns for each datatype in highscores fetched from database along with titles for each column
        //adds all columns to table
        return quizTable;
    }
}

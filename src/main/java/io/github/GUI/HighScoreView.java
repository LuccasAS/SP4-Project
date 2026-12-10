package io.github.GUI;

import io.github.model.HighScore;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class HighScoreView extends View {
    //TODO: highscore table is fetched and used in tableView

    private TableView<HighScore> quizTable;
    private Button returnButton;
    private final Font titleFont = loadCustomFont(52);
    private final Font textFont = loadCustomFont(24);
    private Scene highScoreScene;

    private Runnable onBack;

    public HighScoreView(Runnable onBack) {
        this.onBack = onBack;
    }

    public Button getReturnButton() { return returnButton; }

    //todo: finish with tableview
    @Override
    public Scene createScene() {
        quizTable = new TableView<>();

        Label title = new Label("LEADERBOARD");
        title.setFont(titleFont);

        returnButton = createCustomButton("Return", 80, 165,
                createButtonBackground(BUTTON_PICTURE_GENERAL), textFont);


        //todo: arrange layout, looks ass but this works
        BorderPane mainLayout = new BorderPane();
        GridPane centerLayout = new GridPane(10,10);
        centerLayout.setBackground(BACKGROUND);

        centerLayout.add(title , 1,0);
        centerLayout.add(quizTable, 0, 1);
        centerLayout.add(returnButton, 2, 1);
        centerLayout.setAlignment(Pos.TOP_CENTER);

        mainLayout.setCenter(centerLayout);

        highScoreScene = new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
        return highScoreScene;
    }

    public TableView<HighScore> createTableView(){
        //todo: createTable view
        //creates columns for each datatype in highscores fetched from database along with titles for each column
        //adds all columns to table
        return quizTable;
    }

    public void highScoreMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
    }
}

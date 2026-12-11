package io.github.GUI;

import io.github.logic.GameModeType;
import io.github.model.HighScore;
import io.github.service.HighScoreService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;

public class HighScoreView extends View {
    //TODO: highscore table is fetched and used in tableView

    private GridPane leaderBoard;
    private Button returnButton;
    private final Font titleFont = loadCustomFont(52);
    private final Font textFont = loadCustomFont(24);
    private final HighScoreService highScoreService;

    private Runnable onBack;

    public HighScoreView(Runnable onBack, HighScoreService highScoreService) {
        this.onBack = onBack;
        this.highScoreService = highScoreService;
    }

    public Button getReturnButton() { return returnButton; }

    //todo: finish with tableview
    @Override
    public Scene createScene() {
        leaderBoard = createLeaderboard();

        Label title = new Label("LEADERBOARD");
        title.setFont(titleFont);

        returnButton = createCustomButton("Return", 80, 165,
                createButtonBackground(BUTTON_PICTURE_GENERAL), textFont);


        //todo: arrange layout, looks ass but this works
        BorderPane mainLayout = new BorderPane();
        GridPane centerLayout = new GridPane(10,10);
        centerLayout.setBackground(BACKGROUND);

        centerLayout.add(title , 1,0);
        centerLayout.add(leaderBoard, 0, 1);
        centerLayout.add(returnButton, 2, 1);
        centerLayout.setAlignment(Pos.TOP_CENTER);

        mainLayout.setCenter(centerLayout);

        return new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
    }

    public GridPane createLeaderboard(){
        //todo: create nice leaderboard using arraylist
        leaderBoard = new GridPane();
        ArrayList<HighScore> highScores = highScoreService.getLeaderboard(GameModeType.QUIZ);
        for (int i = 0; i < highScores.size(); i++){
            Label line = new Label(highScores.get(i).toString());
            leaderBoard.add(line, 0, i);
        }
        return leaderBoard;
    }

    public void highScoreMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
    }
}

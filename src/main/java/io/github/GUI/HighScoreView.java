package io.github.GUI;

import io.github.logic.GameModeType;
import io.github.model.HighScore;
import io.github.service.HighScoreService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;

public class HighScoreView extends View {

    private GridPane leaderBoard;
    private Button returnButton;
    private final Font titleFont = loadCustomFont(52);
    private final Font textFont = loadCustomFont(24);
    private final HighScoreService highScoreService;

    private final Runnable onBack;

    public HighScoreView(Runnable onBack, HighScoreService highScoreService) {
        this.onBack = onBack;
        this.highScoreService = highScoreService;
    }

    public Button getReturnButton() { return returnButton; }

    @Override
    public Scene createScene() {
        leaderBoard = createLeaderboard();

        Label title = new Label("LEADERBOARD");
        title.setFont(titleFont);
        title.setTextFill(TEXT_COLOR);

        returnButton = createCustomButton("Return", 80, 165,
                createBackground(BUTTON_PICTURE_GENERAL), textFont);

        GridPane mainLayout = new GridPane(GRID_HGAP,GRID_VGAP);

        mainLayout.add(title , 0,0);
        mainLayout.add(leaderBoard, 0, 1);
        mainLayout.add(returnButton, 2, 1);
        mainLayout.setAlignment(Pos.TOP_CENTER);

        mainLayout.setBackground(BACKGROUND_NO_SNAKE);

        return new Scene(mainLayout, SCENE_WIDTH, SCENE_HEIGHT);
    }

    public GridPane createLeaderboard(){
        leaderBoard = new GridPane();
        ArrayList<HighScore> highScores = highScoreService.getLeaderboard(GameModeType.QUIZ);
        for (int i = 0; i < highScores.size(); i++){
            Label line = new Label((i+1) + ". " + highScores.get(i).toString());
            line.setTextFill(TEXT_COLOR);
            line.setFont(textFont);
            leaderBoard.add(line, 0, i);
        }
        leaderBoard.setBackground(BACKGROUND_COLOR);
        return leaderBoard;
    }

    public void highScoreMenu(Stage window) {
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
    }
}

package io.github.GUI;

import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.TilePane;

public class HighScoreView extends View {
    TableView<HighScore> table;

    @Override
    public Scene createScene() {

        table = new TableView<>();

        GridPane mainLayout = new GridPane();

        return new Scene(mainLayout);
    }
}

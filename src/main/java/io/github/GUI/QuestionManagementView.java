package io.github.GUI;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class QuestionManagementView extends View{
    //TODO: make layouts, objects, filechooser, tableview for uploaded datasets?

    private static final double BUTTON_HEIGHT = 80;
    private static final double BUTTON_WIDTH = 165;

    private final Runnable onBack;
    private FileChooser fileChooser;

    private Button returnButton;
    private Button uploadButton;
    private Button viewTablesButton; //? En oversigt måske, skal muligvis have et andet view
    private final Font titleFont = loadCustomFont(48);
    private final Font textFont = loadCustomFont(18);

    private Scene questionManagementScene;

    public QuestionManagementView(Runnable onBack) {
        this.onBack = onBack;
    }

    public Button getReturnButton() {
        return returnButton;
    }

    public Button getUploadButton() {
        return uploadButton;
    }

    public Button getViewTablesButton() {
        return viewTablesButton;
    }

    @Override
    public Scene createScene() {
        Label title = new Label("Manage Questions");
        title.setFont(titleFont);

        returnButton = createCustomButton("Return",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);
        uploadButton = createCustomButton("Upload\nquestions",
                BUTTON_HEIGHT, BUTTON_WIDTH, BUTTONBACKGROUND, textFont);

        GridPane mainLayout = new GridPane();
        mainLayout.add(title, 1, 0);
        mainLayout.add(returnButton, 3, 0);
        mainLayout.add(uploadButton, 0, 2);
        mainLayout.setBackground(BACKGROUND);

        questionManagementScene = new Scene(mainLayout);
        return questionManagementScene;
    }

    public void setQuestionManagementMenu(Stage window){
        Scene scene = createScene();
        window.setScene(scene);
        window.setTitle(SceneManager.GAME_NAME);

        getReturnButton().setOnAction(e -> onBack.run());
        getUploadButton().setOnAction(e->{
            fileChooser = new FileChooser();
            fileChooser.showOpenDialog(window);
            //todo: teacher can choose a csv file that is saved to a database table
        });
        getViewTablesButton().setOnAction(e->{
            //todo: show all datasets associated with specific teacher
        });

    }
}

package io.github.GUI;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.stage.Screen;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public abstract class View {
    public static final String BUTTON_PICTURE_GENERAL = "src/main/resources/UIResources/newButton.png";
    public static final String BACKGROUND_PICTURE_LIBRARY = "src/main/resources/UIResources/library no snake.png";
    public static final String BACKGROUND_WITH_SNAKE = "src/main/resources/UIResources/LIBWITHSNAKE.png";
    public static final String TITLE_IMAGE = "src/main/resources/UIResources/title.png";
    // Vinduet tilpasses skærmen (uden menulinje og Dock), så det ikke går ud over kanten
    public static final int SCENE_WIDTH = (int) Screen.getPrimary().getVisualBounds().getWidth();
    public static final int SCENE_HEIGHT = (int) Screen.getPrimary().getVisualBounds().getHeight() - 30; // plads til titelbjælken
    public static final int GRID_HGAP = 10;
    public static final int GRID_VGAP = 10;
    public static final Background BACKGROUND = createBackground(BACKGROUND_WITH_SNAKE, true);
    public static final Background BACKGROUND_NO_SNAKE = createBackground(BACKGROUND_PICTURE_LIBRARY, true);
    public static final Background BUTTONBACKGROUND = createBackground(BUTTON_PICTURE_GENERAL);
    public static final Background BACKGROUND_COLOR = new Background(new BackgroundFill(Color.rgb(94,94,50), CornerRadii.EMPTY, Insets.EMPTY));
    public static final Paint TEXT_COLOR = Color.rgb(252,223, 186);

    //overskrives i alle udvidende klasser
    public Scene createScene(){
        StackPane layout = new StackPane();
        return new Scene(layout, SCENE_WIDTH, SCENE_HEIGHT);
    }

    public static Button createCustomButton(String text, double height, double width, Background background, Font font){
        Button button = new Button(text);
        button.setBackground(background);
        button.setPrefSize(width, height);
        button.setFont(font);
        return button;
    }

    // Bruges til knapper: billedet bevarer sin form og bliver inden for knappen
    public static Background createBackground(String path){
        return createBackground(path, false);
    }

    // fillWindow = true bruges til sidebaggrunde: billedet dækker hele vinduet (cover)
    public static Background createBackground(String path, boolean fillWindow){
        FileInputStream input = null;
        try {
            input = new FileInputStream(path);
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

        Background bg = new Background(new BackgroundFill(Color.BISQUE,
                CornerRadii.EMPTY,
                Insets.EMPTY));

        if (input != null) {
            Image i = new Image(input);
            BackgroundSize size = fillWindow
                    ? new BackgroundSize(1.0, 1.0, true, true, false, true)
                    : new BackgroundSize(330, 160, false, false, true, false);
            BackgroundImage bgi = new BackgroundImage(i, BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    fillWindow ? BackgroundPosition.CENTER : BackgroundPosition.DEFAULT,
                    size);
            bg = new Background(bgi);
        }

        return bg;
    }

    public static Font loadCustomFont(double size){
        return Font.loadFont(View.class.getResourceAsStream("/fonts/pixelFont.ttf"), size);
    }

    public static ImageView createImageView(String path){
        FileInputStream input = null;
        try {
            input = new FileInputStream(path);
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        Image i = new Image(input);
        return new ImageView(i);
    }
}

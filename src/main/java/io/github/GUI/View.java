package io.github.GUI;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public abstract class View {
    public static final String BUTTON_PICTURE_GENERAL = "src/main/resources/UIResources/button1pressed.png";
    public static final double SCENE_WIDTH = 1920;
    public static final double SCENE_HEIGHT = 1080;
    public static final Background BACKGROUND = new Background(new BackgroundFill(Color.GREENYELLOW, CornerRadii.EMPTY, Insets.EMPTY));
    public static final Background BUTTONBACKGROUND = createButtonBackground(BUTTON_PICTURE_GENERAL);

    //overskrives i alle udvidende klasser
    public Scene createScene(){
        StackPane layout = new StackPane();
        return new Scene(layout, SCENE_WIDTH, SCENE_HEIGHT);
    }
    //return scene, abstract 4476444reeeuyhgfddrkjrejjhmdfg <- cat ass on keyboard


    public static Button createCustomButton(String text, double height, double width, Background background, Font font){
        Button button = new Button(text);
        button.setBackground(background);
        button.setPrefSize(width, height);
        button.setFont(font);
        return button;
    }

    public static Background createButtonBackground(String path){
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
            BackgroundSize size = new BackgroundSize(330, 160, false, false, true, false);
            BackgroundImage bgi = new BackgroundImage(i, BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.DEFAULT,
                    size);
            bg = new Background(bgi);
        }

        return bg;
    }

    public static Font loadCustomFont(double size){
        return Font.loadFont(View.class.getResourceAsStream("/fonts/pixelFont.ttf"), size);

        //return new Font("Times New Roman", size);
    }

    public static ImageView createImageView(String path){
        FileInputStream input = null;
        try {
            input = new FileInputStream(path);
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        Image i = new Image(input);
        ImageView iw = new ImageView(i);
        return iw;
    }
}

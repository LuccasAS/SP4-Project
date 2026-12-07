package io.github.GUI;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;

public abstract class View {
    public static final String BUTTON_PICTURE_GENERAL = "src/main/resources/buttons/button1.png";
    public static final double SCENE_WIDTH = 1920;
    public static final double SCENE_HEIGHT = 1080;

    //overskrives i alle udvidende klasser
    public Scene createScene(){
        StackPane layout = new StackPane();
        return new Scene(layout, SCENE_WIDTH, SCENE_HEIGHT);
    }
    //return scene, abstract 4476444reeeuyhgfddrkjrejjhmdfg <- cat ass on keyboard


    public Button createCustomButton(String text, double height, double width, Background background, Font font){
        Button button = new Button(text);
        button.setBackground(background);
        button.setPrefSize(width, height);
        button.setFont(font);
        return button;
    }

    public Background createButtonBackground(String path){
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

    public Font loadCustomFont(double size){
        /*Font font;
        try {
            font = Font.loadFont(getClass().getResourceAsStream("/Users/schwartznaya/IdeaProjects/SP4-Project/src/main/resources/fonts/pixelFont.ttf"), size);
        } catch (RuntimeException e){
            System.out.println(e.getMessage());
            font = new Font("Times New Roman", size);
        }*/
        return new Font("Times New Roman", size);
    }
}

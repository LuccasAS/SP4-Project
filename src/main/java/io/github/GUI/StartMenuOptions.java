package io.github.GUI;

public enum StartMenuOptions {
    STARTGAME ("Start Game"),
    HOSTGAME ("Host Game"),
    LOGIN ("Log In"),
    EXIT ("Exit");

    private final String text;
    //Runnable runnable;

    StartMenuOptions(String text) {
        this.text = text;
        //this.runnable = runnable;
    }

    public String getText() {
        return text;
    }
}

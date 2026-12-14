package io.github.GUI;

public enum StartMenuOptions {
    STARTGAME ("Start Game"),
    LEADERBOARD ("Leaderboard"),
    LOGIN ("Log In"),
    EXIT ("Exit");

    private final String text;

    StartMenuOptions(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

}

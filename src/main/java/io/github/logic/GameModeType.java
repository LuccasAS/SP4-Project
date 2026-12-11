package io.github.logic;

public enum GameModeType {
    QUIZ ("Quiz"),
    WORD ("Word");

    private String name;

    GameModeType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

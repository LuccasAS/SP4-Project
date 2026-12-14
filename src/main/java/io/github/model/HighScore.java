package io.github.model;

import io.github.logic.GameModeType;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDateTime;


public record HighScore(String username, int score, GameModeType mode, LocalDateTime date) {

    @NotNull
    @Override
    public String toString() {
        return username + " | Score: " + score + " Gamemode: " + mode;
    }
}

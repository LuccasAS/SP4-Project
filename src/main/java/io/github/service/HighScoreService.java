package io.github.service;

import io.github.logic.GameModeType;
import io.github.model.HighScore;
import io.github.model.User;
import io.github.repositories.HighScoreRepository;

import java.util.ArrayList;
import java.util.Optional;


public class HighScoreService {
    public static final int LEADERBOARD_SIZE = 10;

    private final HighScoreRepository highScoreRepository;
    private final UserService userService;

    public HighScoreService(HighScoreRepository highScoreRepository, UserService userService) {
        this.highScoreRepository = highScoreRepository;
        this.userService = userService;
    }

    public boolean saveScore(int score, GameModeType mode) {
        User user = userService.getCurrentUser();
        if (user == null || score <= 0) {
            return false;
        }

        int previousBest = highScoreRepository.getBestScoreBlocking(user.id(), mode);
        highScoreRepository.saveBlocking(user.id(), score, mode);
        return score > previousBest;
    }

    public ArrayList<HighScore> getLeaderboard(GameModeType mode) {
        return highScoreRepository.getTopBlocking(mode, LEADERBOARD_SIZE);
    }

    public Optional<HighScore> getHighScore(GameModeType mode) {
        User user = userService.getCurrentUser();
        if (user == null || mode == null) {
            return Optional.empty();
        }
        return Optional.of(highScoreRepository.getForUserBlocking(user.id(), mode, 1).getFirst());
    }
}

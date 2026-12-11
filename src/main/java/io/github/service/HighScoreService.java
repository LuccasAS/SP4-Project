package io.github.service;

import io.github.logic.GameModeType;
import io.github.model.HighScore;
import io.github.model.User;
import io.github.repositories.HighScoreRepository;

import java.util.ArrayList;


public class HighScoreService {
    public static final int LEADERBOARD_SIZE = 10;
    public static final int USER_SCORES_SIZE = 5;

    private final HighScoreRepository highScoreRepository;
    private final UserService userService;

    public HighScoreService(HighScoreRepository highScoreRepository, UserService userService) {
        this.highScoreRepository = highScoreRepository;
        this.userService = userService;
    }

    public boolean saveScore(int score, GameModeType mode) {
        User user = userService.getCurrentUser();
        if (user == null) {
            throw new IllegalStateException("Kan ikke gemme en score, når ingen er logget ind");
        }

        int previousBest = highScoreRepository.getBestScoreBlocking(user.id(), mode);
        highScoreRepository.saveBlocking(user.id(), score, mode);
        return score > previousBest;
    }

    public ArrayList<HighScore> getLeaderboard(GameModeType mode) {
        return highScoreRepository.getTopBlocking(mode, LEADERBOARD_SIZE);
    }

    public ArrayList<HighScore> getMyScores(GameModeType mode) {
        User user = userService.getCurrentUser();
        if (user == null) {
            return new ArrayList<>();
        }
        return highScoreRepository.getForUserBlocking(user.id(), mode, USER_SCORES_SIZE);
    }
}

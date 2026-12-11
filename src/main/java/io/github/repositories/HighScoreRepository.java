package io.github.repositories;

import io.github.logic.GameModeType;
import io.github.model.HighScore;
import io.github.util.SQLConnection;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class HighScoreRepository extends Repository {

    public HighScoreRepository(SQLConnection sqlConnection) {
        super(sqlConnection);
        createTableBlocking();
    }

    @Override
    protected void createTableBlocking() {
        sqlConnection.execute("""
                CREATE TABLE IF NOT EXISTS highscores (
                    id         INT NOT NULL AUTO_INCREMENT,
                    user_id    INT NOT NULL,
                    score      INT NOT NULL,
                    mode       VARCHAR(16) NOT NULL,
                    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    PRIMARY KEY (id),
                    FOREIGN KEY (user_id) REFERENCES users(id)
                    )""");
    }

    public void saveBlocking(int userId, int score, GameModeType mode) {
        sqlConnection.execute("INSERT INTO highscores (user_id, score, mode) VALUES (?, ?, ?)",
                userId, score, mode.name());
    }

    public ArrayList<HighScore> getTopBlocking(GameModeType mode, int limit) {
        ArrayList<HighScore> highScores = new ArrayList<>();
        sqlConnection.query("""
                        SELECT u.username, MAX(h.score) AS best_score
                        FROM highscores h
                        JOIN users u ON u.id = h.user_id
                        WHERE h.mode = ?
                        GROUP BY u.username
                        ORDER BY best_score DESC
                        LIMIT ?""",
                rs -> highScores.add(new HighScore(rs.getString("username"), rs.getInt("best_score"), mode, null)),
                mode.name(), limit);
        return highScores;
    }

    public ArrayList<HighScore> getForUserBlocking(int userId, GameModeType mode, int limit) {
        ArrayList<HighScore> highScores = new ArrayList<>();
        sqlConnection.query("""
                        SELECT u.username, h.score, h.mode, h.created_at
                        FROM highscores h
                        JOIN users u ON u.id = h.user_id
                        WHERE h.user_id = ? AND h.mode = ?
                        ORDER BY h.score DESC, h.created_at ASC
                        LIMIT ?""",
                rs -> highScores.add(toHighScore(rs)),
                userId, mode.name(), limit);
        return highScores;
    }

    public int getBestScoreBlocking(int userId, GameModeType mode) {
        // AtomicInteger fordi man ikke kan ændre en almindelig int inde i en lambda
        AtomicInteger best = new AtomicInteger(0);
        sqlConnection.query("SELECT MAX(score) AS best FROM highscores WHERE user_id = ? AND mode = ?",
                rs -> best.set(rs.getInt("best")),
                userId, mode.name());
        return best.get();
    }

    private HighScore toHighScore(ResultSet rs) throws SQLException {
        return new HighScore(rs.getString("username"), rs.getInt("score"),
                GameModeType.valueOf(rs.getString("mode")), rs.getTimestamp("created_at").toLocalDateTime());
    }
}

package io.github;

import io.github.GUI.SceneManager;
import io.github.repositories.HighScoreRepository;
import io.github.repositories.UserRepository;
import io.github.service.HighScoreService;
import io.github.service.HttpService;
import io.github.service.TriviaService;
import io.github.service.UserService;
import io.github.util.SQLConnection;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    String username = System.getenv("USERNAME");
    String password = System.getenv("PASSWORD");
    SQLConnection sqlConnection = new SQLConnection(username, password, "34.32.76.81", 3306, "snake", 2);
    HighScoreRepository highScoreRepository = new HighScoreRepository(sqlConnection);
    UserRepository userRepository = new UserRepository(sqlConnection);

    UserService userService = new UserService(userRepository);
    HighScoreService highScoreService = new HighScoreService(highScoreRepository, userService);
    HttpService httpService = new HttpService();
    TriviaService triviaService = new TriviaService(httpService);

    SceneManager sceneManager = new SceneManager(userService, triviaService, highScoreService);

    @Override
    public void start(Stage window) throws Exception {
        sceneManager.start(window);
    }

    static void main(String[] args) {
        launch(args);
    }
}

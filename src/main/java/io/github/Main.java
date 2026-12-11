package io.github;

import io.github.GUI.SceneManager;
import io.github.repositories.UserRepository;
import io.github.service.UserService;
import io.github.util.SQLConnection;
import javafx.stage.Stage;

public class Main {
    static void main() {
        String username = System.getenv("USERNAME");
        String password = System.getenv("PASSWORD");
        SQLConnection sqlConnection = new SQLConnection(username, password, "project-26cb983e-8d1e-49b5-996:europe-west10:free-trial-first-project", "snake", 2);
        UserRepository userRepository = new UserRepository(sqlConnection);
        UserService userService = new UserService(userRepository);

        SceneManager sceneManager = new SceneManager(userService);

        Stage window = new Stage();
        sceneManager.start(window);
    }
}

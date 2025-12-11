package com.example.practicdsharov;

import com.example.practicdsharov.Database.Database;
import com.example.practicdsharov.Utils.SceneLoader;
import java.io.IOException;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        SceneLoader.load(
            stage,
            "/com/example/practicdsharov/View/AuthView.fxml"
        );

        Database.createIfNotExists();
    }

    public static void main(String[] args) {
        launch();
    }
}

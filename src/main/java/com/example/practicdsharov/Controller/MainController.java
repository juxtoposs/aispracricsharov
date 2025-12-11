package com.example.practicdsharov.Controller;

import com.example.practicdsharov.Utils.SceneLoader;
import java.io.IOException;
import javafx.stage.Stage;

public class MainController {

    private MainController() {}

    public static void ShowAdminPanel(Stage currentStage) throws IOException {
        SceneLoader.load(
            currentStage,
                "/com/example/practicdsharov/View/Admin/AdminPanel.fxml"
        );
    }

    public static void ShowLoginPanel(Stage currentStage) throws IOException {
        SceneLoader.load(
                currentStage,
                "/com/example/practicdsharov/View/AuthView.fxml"
        );
    }

    public static void ShowTeacherPanel(Stage currentStage) throws IOException {
        SceneLoader.load(
                currentStage,
                "/com/example/practicdsharov/View/Teacher/Teacher.fxml"
        );
    }

    public static void ShowStudentPanel(Stage currentStage) throws IOException {
        SceneLoader.load(
                currentStage,
                "/com/example/practicdsharov/View/Student/Student.fxml"
        );
    }

}

package org.example;

import hibernate.db;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import scene.SceneManager;

public class Starter extends Application {
    public static void main(String[] args) {


        launch();
    }
    @Override
    public void start(Stage stage) throws Exception {

        SceneManager.setStage(stage);
        SceneManager.switchPgae("/view/login/login_page.fxml");
    }
}

package com.mogu.benri;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class BL_Window extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        URL FXML_URL = getClass().getResource("/window.fxml");
        FXMLLoader loader = new FXMLLoader(FXML_URL);

        Scene scene = new Scene(loader.load(), 900, 600);

        stage.setResizable(false);
        stage.setScene(scene);
        stage.setTitle("Benri_Launcher");
        stage.show();
        stage.setY(Screen.getPrimary().getBounds().getHeight() / 2 - 300);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package com.example.lab_java;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader f = new FXMLLoader(Main.class.getResource("ConverterView.fxml"));
        Scene s = new Scene(f.load(), 300, 250);
        stage.setTitle("lab");
        stage.setScene(s);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
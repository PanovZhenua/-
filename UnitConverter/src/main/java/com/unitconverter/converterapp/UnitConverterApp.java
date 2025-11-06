package com.unitconverter.converterapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class UnitConverterApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(
                Objects.requireNonNull(getClass().getResource("/com/unitconverter/converterapp/views/main.fxml")));
        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("views/styles.css")).toExternalForm());
        primaryStage.setTitle("Конвертер единиц");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

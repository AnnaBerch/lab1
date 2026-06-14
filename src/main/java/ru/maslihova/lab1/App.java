package ru.maslihova.lab1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/ru/maslihova/lab1/ConverterView.fxml"));
        Scene scene = new Scene(loader.load(), 440, 520);
        scene.getStylesheets().add(App.class.getResource("/ru/maslihova/lab1/styles.css").toExternalForm());

        stage.setTitle("Конвертер углов");
        stage.setScene(scene);
        stage.setMinWidth(380);
        stage.setMinHeight(480);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

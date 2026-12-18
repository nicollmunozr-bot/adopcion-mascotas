package cl.adopcion;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        stage.setScene(new Scene(new StackPane(new Label("Adopción de mascotas")), 900, 600));
        stage.setTitle("Adopción de mascotas");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
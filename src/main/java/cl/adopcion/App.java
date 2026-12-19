package cl.adopcion;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/cl/adopcion/view/solicitudes.fxml"));
        Parent raiz = loader.load();
        stage.setScene(new Scene(raiz));
        stage.setTitle("Adopción de mascotas");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
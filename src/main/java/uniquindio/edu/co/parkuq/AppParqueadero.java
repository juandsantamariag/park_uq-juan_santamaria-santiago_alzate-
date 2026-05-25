package uniquindio.edu.co.parkuq;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import uniquindio.edu.co.parkuq.viewcontroller.NavegadorVistas;

import java.io.IOException;

public class AppParqueadero extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                AppParqueadero.class.getResource(NavegadorVistas.RUTA_LOGIN));
        Scene scene = new Scene(fxmlLoader.load(), 460, 500);
        NavegadorVistas.aplicarEstilos(scene);
        stage.setTitle("ParkUq - Universidad del Quindío");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}

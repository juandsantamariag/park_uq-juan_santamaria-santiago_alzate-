package uniquindio.edu.co.parkuq.viewcontroller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import uniquindio.edu.co.parkuq.AppParqueadero;

import java.io.IOException;

public class NavegadorVistas {

    public static final String RUTA_LOGIN = "/uniquindio/edu/co/parkuq/view/login-view.fxml";
    public static final String RUTA_OPERADOR = "/uniquindio/edu/co/parkuq/view/operador-view.fxml";
    public static final String RUTA_ADMIN = "/uniquindio/edu/co/parkuq/view/admin-view.fxml";
    private static final String RUTA_CSS = "/uniquindio/edu/co/parkuq/view/parkuq.css";

    public static void aplicarEstilos(Scene scene) {
        if (AppParqueadero.class.getResource(RUTA_CSS) != null) {
            scene.getStylesheets().add(AppParqueadero.class.getResource(RUTA_CSS).toExternalForm());
        }
    }

    public static void abrirLogin(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(AppParqueadero.class.getResource(RUTA_LOGIN));
        Scene scene = new Scene(loader.load(), 460, 500);
        aplicarEstilos(scene);
        stage.setTitle("ParkUq - Universidad del Quindío");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    public static void abrirOperador(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(AppParqueadero.class.getResource(RUTA_OPERADOR));
        Scene scene = new Scene(loader.load(), 820, 620);
        aplicarEstilos(scene);
        stage.setTitle("ParkUq - Panel Operador");
        stage.setResizable(true);
        stage.setScene(scene);
        stage.show();
    }

    public static void abrirAdmin(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(AppParqueadero.class.getResource(RUTA_ADMIN));
        Scene scene = new Scene(loader.load(), 820, 620);
        aplicarEstilos(scene);
        stage.setTitle("ParkUq - Panel Administrador");
        stage.setResizable(true);
        stage.setScene(scene);
        stage.show();
    }

    public static Stage obtenerStage(Node nodo) {
        return (Stage) nodo.getScene().getWindow();
    }
}

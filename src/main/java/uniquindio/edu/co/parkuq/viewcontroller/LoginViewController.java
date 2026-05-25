package uniquindio.edu.co.parkuq.viewcontroller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import uniquindio.edu.co.parkuq.exception.CredencialesInvalidasException;
import uniquindio.edu.co.parkuq.model.Empleado;
import uniquindio.edu.co.parkuq.model.RolUsuario;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginViewController extends BaseViewController implements Initializable {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtContrasena;

    @FXML
    private ComboBox<RolUsuario> cmbRol;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        inicializarViewController();
        cmbRol.getItems().add(RolUsuario.OPERADOR);
        cmbRol.getItems().add(RolUsuario.ADMINISTRADOR);
        cmbRol.getSelectionModel().selectFirst();
    }

    @FXML
    private void onIngresarClick() {
        if (campoVacio(txtUsuario) || contrasenaVacia(txtContrasena)) {
            mostrarError("Usuario y contraseña son obligatorios.");
            return;
        }
        if (cmbRol.getValue() == null) {
            mostrarError("Debe seleccionar un rol.");
            return;
        }

        try {
            Empleado empleado = parqueaderoController.validarAcceso(
                    txtUsuario.getText().trim(),
                    txtContrasena.getText(),
                    cmbRol.getValue());

            mostrarInfo("Bienvenido, " + empleado.getNombre());
            Stage stage = NavegadorVistas.obtenerStage(txtUsuario);
            if (cmbRol.getValue() == RolUsuario.ADMINISTRADOR) {
                NavegadorVistas.abrirAdmin(stage);
            } else {
                NavegadorVistas.abrirOperador(stage);
            }
        } catch (CredencialesInvalidasException e) {
            mostrarError(e.getMessage());
        } catch (IOException e) {
            mostrarError("No se pudo abrir la pantalla: " + e.getMessage());
        }
    }
}

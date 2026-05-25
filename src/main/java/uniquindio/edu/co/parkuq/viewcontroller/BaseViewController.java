package uniquindio.edu.co.parkuq.viewcontroller;

import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import uniquindio.edu.co.parkuq.controller.ParqueaderoController;

public class BaseViewController {

    protected ParqueaderoController parqueaderoController;

    protected void inicializarViewController() {
        parqueaderoController = ParqueaderoController.getInstance();
    }

    protected void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    protected void mostrarError(String mensaje) {
        mostrarAlerta(Alert.AlertType.ERROR, "Error", mensaje);
    }

    protected void mostrarInfo(String mensaje) {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Información", mensaje);
    }

    protected void mostrarExito(String mensaje) {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", mensaje);
    }

    protected boolean campoVacio(TextField campo) {
        boolean estaVacio = true;
        if (campo != null) {
            if (campo.getText() != null) {
                estaVacio = campo.getText().trim().isEmpty();
            }
        }
        return estaVacio;
    }

    protected boolean contrasenaVacia(PasswordField campo) {
        boolean estaVacia = true;
        if (campo != null) {
            if (campo.getText() != null) {
                estaVacia = campo.getText().trim().isEmpty();
            }
        }
        return estaVacia;
    }

    protected double parsearDouble(String texto, double valorPorDefecto) {
        double valor = valorPorDefecto;
        if (texto != null) {
            if (!texto.trim().isEmpty()) {
                try {
                    valor = Double.parseDouble(texto.trim());
                } catch (NumberFormatException e) {
                    valor = valorPorDefecto;
                }
            }
        }
        return valor;
    }

    protected int parsearEntero(String texto, int valorPorDefecto) {
        int valor = valorPorDefecto;
        if (texto != null) {
            if (!texto.trim().isEmpty()) {
                try {
                    valor = Integer.parseInt(texto.trim());
                } catch (NumberFormatException e) {
                    valor = valorPorDefecto;
                }
            }
        }
        return valor;
    }
}

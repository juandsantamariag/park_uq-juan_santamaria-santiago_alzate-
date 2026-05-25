package uniquindio.edu.co.parkuq.viewcontroller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import uniquindio.edu.co.parkuq.exception.CampoVacioException;
import uniquindio.edu.co.parkuq.model.*;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AdminViewController extends BaseViewController implements Initializable {

    @FXML
    private TextField txtCodigoEspacio;

    @FXML
    private ComboBox<TipoVehiculo> cmbTipoEspacio;

    @FXML
    private ComboBox<EstadoEspacio> cmbEstadoEspacio;

    @FXML
    private TextField txtUbicacionEspacio;

    @FXML
    private ListView<String> lstEspacios;

    @FXML
    private ComboBox<TipoVehiculo> cmbTipoTarifa;

    @FXML
    private TextField txtValorTarifa;

    @FXML
    private TextField txtDescuentoTarifa;

    @FXML
    private ListView<String> lstTarifas;

    @FXML
    private TextField txtNombreUsuario;

    @FXML
    private TextField txtIdUsuario;

    @FXML
    private ComboBox<TipoUsuario> cmbTipoUsuario;

    @FXML
    private ListView<String> lstUsuarios;

    private ObservableList<String> listaEspacios;
    private ObservableList<String> listaTarifas;
    private ObservableList<String> listaUsuarios;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        inicializarViewController();
        cmbTipoEspacio.setItems(FXCollections.observableArrayList(TipoVehiculo.values()));
        cmbTipoTarifa.setItems(FXCollections.observableArrayList(TipoVehiculo.values()));
        cmbTipoUsuario.setItems(FXCollections.observableArrayList(TipoUsuario.values()));
        cmbEstadoEspacio.getItems().add(EstadoEspacio.DISPONIBLE);
        cmbEstadoEspacio.getItems().add(EstadoEspacio.OCUPADO);
        cmbEstadoEspacio.getItems().add(EstadoEspacio.FUERA_DE_SERVICIO);
        cmbTipoEspacio.getSelectionModel().selectFirst();
        cmbTipoTarifa.getSelectionModel().selectFirst();
        cmbTipoUsuario.getSelectionModel().selectFirst();
        cmbEstadoEspacio.getSelectionModel().selectFirst();

        listaEspacios = FXCollections.observableArrayList();
        listaTarifas = FXCollections.observableArrayList();
        listaUsuarios = FXCollections.observableArrayList();
        lstEspacios.setItems(listaEspacios);
        lstTarifas.setItems(listaTarifas);
        lstUsuarios.setItems(listaUsuarios);

        refrescarListas();
    }

    private void refrescarListas() {
        ArrayList<EspacioParqueadero> espacios = parqueaderoController.obtenerEspacios();
        listaEspacios.clear();
        for (int i = 0; i < espacios.size(); i++) {
            listaEspacios.add(espacios.get(i).toString());
        }

        ArrayList<Tarifa> tarifas = parqueaderoController.obtenerTarifas();
        listaTarifas.clear();
        for (int i = 0; i < tarifas.size(); i++) {
            listaTarifas.add(tarifas.get(i).toString());
        }

        ArrayList<Usuario> usuarios = parqueaderoController.obtenerUsuarios();
        listaUsuarios.clear();
        for (int i = 0; i < usuarios.size(); i++) {
            listaUsuarios.add(usuarios.get(i).toString());
        }
    }

    @FXML
    private void onCrearEspacioClick() {
        try {
            int codigo = parsearEntero(txtCodigoEspacio.getText(), -1);
            if (codigo <= 0) {
                mostrarError("Ingrese un código de espacio válido.");
                return;
            }
            if (cmbTipoEspacio.getValue() == null || cmbEstadoEspacio.getValue() == null || campoVacio(txtUbicacionEspacio)) {
                mostrarError("Complete tipo, estado y ubicación.");
                return;
            }
            parqueaderoController.getGestorEspacios().crearEspacio(
                    new EspacioParqueadero(codigo, cmbTipoEspacio.getValue(),
                            cmbEstadoEspacio.getValue(), txtUbicacionEspacio.getText().trim()));
            mostrarExito("Espacio creado.");
            refrescarListas();
        } catch (CampoVacioException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onActualizarEspacioClick() {
        try {
            int codigo = parsearEntero(txtCodigoEspacio.getText(), -1);
            if (codigo <= 0) {
                mostrarError("Ingrese un código de espacio válido.");
                return;
            }
            if (cmbTipoEspacio.getValue() == null || cmbEstadoEspacio.getValue() == null || campoVacio(txtUbicacionEspacio)) {
                mostrarError("Complete tipo, estado y ubicación.");
                return;
            }
            parqueaderoController.getGestorEspacios().actualizarEspacio(
                    new EspacioParqueadero(codigo, cmbTipoEspacio.getValue(),
                            cmbEstadoEspacio.getValue(), txtUbicacionEspacio.getText().trim()));
            mostrarExito("Espacio actualizado.");
            refrescarListas();
        } catch (CampoVacioException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEliminarEspacioClick() {
        try {
            int codigo = parsearEntero(txtCodigoEspacio.getText(), -1);
            if (codigo <= 0) {
                mostrarError("Ingrese un código de espacio válido.");
                return;
            }
            parqueaderoController.getGestorEspacios().eliminarEspacio(codigo);
            mostrarExito("Espacio eliminado.");
            refrescarListas();
        } catch (CampoVacioException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onGuardarTarifaClick() {
        if (cmbTipoTarifa.getValue() == null || campoVacio(txtValorTarifa)) {
            mostrarError("Seleccione tipo e ingrese valor por hora.");
            return;
        }
        double valor = parsearDouble(txtValorTarifa.getText(), -1);
        double descuento = parsearDouble(txtDescuentoTarifa.getText(), 0.0);
        if (valor <= 0) {
            mostrarError("El valor por hora debe ser mayor a cero.");
            return;
        }
        if (descuento < 0 || descuento > 1) {
            mostrarError("El descuento debe estar entre 0.0 y 1.0.");
            return;
        }
        try {
            parqueaderoController.getGestorTarifas().crearOActualizarTarifa(cmbTipoTarifa.getValue(), valor, descuento);
            mostrarExito("Tarifa guardada.");
            refrescarListas();
        } catch (CampoVacioException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onCrearUsuarioClick() {
        if (campoVacio(txtNombreUsuario) || campoVacio(txtIdUsuario) || cmbTipoUsuario.getValue() == null) {
            mostrarError("Complete nombre, identificación y tipo.");
            return;
        }
        try {
            parqueaderoController.getGestorUsuarios().crearUsuario(txtNombreUsuario.getText().trim(),
                    txtIdUsuario.getText().trim(), cmbTipoUsuario.getValue());
            mostrarExito("Usuario creado.");
            refrescarListas();
        } catch (CampoVacioException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onActualizarUsuarioClick() {
        if (campoVacio(txtIdUsuario) || campoVacio(txtNombreUsuario) || cmbTipoUsuario.getValue() == null) {
            mostrarError("Complete nombre, identificación y tipo.");
            return;
        }
        try {
            parqueaderoController.getGestorUsuarios().actualizarUsuario(
                    new Usuario(txtNombreUsuario.getText().trim(), txtIdUsuario.getText().trim(),
                            cmbTipoUsuario.getValue()));
            mostrarExito("Usuario actualizado.");
            refrescarListas();
        } catch (CampoVacioException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEliminarUsuarioClick() {
        if (campoVacio(txtIdUsuario)) {
            mostrarError("Ingrese la identificación del usuario.");
            return;
        }
        try {
            parqueaderoController.getGestorUsuarios().eliminarUsuario(txtIdUsuario.getText().trim());
            mostrarExito("Usuario eliminado.");
            refrescarListas();
        } catch (CampoVacioException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onCerrarSesionClick() {
        try {
            Stage stage = NavegadorVistas.obtenerStage(txtCodigoEspacio);
            NavegadorVistas.abrirLogin(stage);
        } catch (IOException e) {
            mostrarError("No se pudo volver al login: " + e.getMessage());
        }
    }
}

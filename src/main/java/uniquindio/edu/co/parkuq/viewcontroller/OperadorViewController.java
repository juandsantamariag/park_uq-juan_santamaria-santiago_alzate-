package uniquindio.edu.co.parkuq.viewcontroller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import uniquindio.edu.co.parkuq.exception.*;
import uniquindio.edu.co.parkuq.model.EspacioParqueadero;
import uniquindio.edu.co.parkuq.model.GestorVehiculos;
import uniquindio.edu.co.parkuq.model.TipoVehiculo;
import uniquindio.edu.co.parkuq.model.Vehiculo;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class OperadorViewController extends BaseViewController implements Initializable {

    @FXML
    private TextField txtPlacaIngreso;

    @FXML
    private ComboBox<TipoVehiculo> cmbTipoIngreso;

    @FXML
    private TextField txtNombreConductor;

    @FXML
    private TextField txtIdentificacionConductor;

    @FXML
    private Label lblResultadoIngreso;

    @FXML
    private TextField txtPlacaSalida;

    @FXML
    private TextField txtDescuentoManual;

    @FXML
    private Label lblResultadoSalida;

    @FXML
    private ListView<String> lstVehiculosInternos;

    @FXML
    private Label lblResumenEspacios;

    @FXML
    private ListView<String> lstCeldasLibres;

    @FXML
    private TextField txtHorasLimite;

    @FXML
    private TextArea txtReporte;

    private ObservableList<String> listaInternos;
    private ObservableList<String> listaCeldasLibres;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        inicializarViewController();
        cmbTipoIngreso.setItems(FXCollections.observableArrayList(TipoVehiculo.values()));
        cmbTipoIngreso.getSelectionModel().selectFirst();
        listaInternos = FXCollections.observableArrayList();
        listaCeldasLibres = FXCollections.observableArrayList();
        lstVehiculosInternos.setItems(listaInternos);
        lstCeldasLibres.setItems(listaCeldasLibres);
    }

    @FXML
    private void onRegistrarIngresoClick() {
        if (campoVacio(txtPlacaIngreso) || campoVacio(txtNombreConductor) || campoVacio(txtIdentificacionConductor)) {
            mostrarError("Placa, nombre e identificación del conductor son obligatorios.");
            return;
        }
        if (cmbTipoIngreso.getValue() == null) {
            mostrarError("Seleccione el tipo de vehículo.");
            return;
        }

        try {
            Vehiculo vehiculo = parqueaderoController.registrarIngreso(
                    txtPlacaIngreso.getText().trim(),
                    cmbTipoIngreso.getValue(),
                    txtNombreConductor.getText().trim(),
                    txtIdentificacionConductor.getText().trim());

            lblResultadoIngreso.setText(vehiculo.toString());
            mostrarExito("Vehículo ingresado correctamente.");
            txtPlacaIngreso.clear();
        } catch (PlacaDuplicadaException | EspacioNoDisponibleException | CampoVacioException e) {
            lblResultadoIngreso.setText("");
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onRegistrarSalidaClick() {
        if (campoVacio(txtPlacaSalida)) {
            mostrarError("Ingrese la placa del vehículo.");
            return;
        }

        double descuentoManual = parsearDouble(txtDescuentoManual.getText(), 0.0);
        if (descuentoManual < 0 || descuentoManual > 1) {
            mostrarError("El descuento manual debe estar entre 0.0 y 1.0.");
            return;
        }

        try {
            String placa = txtPlacaSalida.getText().trim();
            double valor = parqueaderoController.registrarSalida(placa, descuentoManual);
            Vehiculo vehiculo = parqueaderoController.getGestorVehiculos().buscarVehiculo(placa.toUpperCase());
            if (vehiculo != null) {
                lblResultadoSalida.setText(vehiculo.toString());
            } else {
                lblResultadoSalida.setText("Salida registrada. Valor a pagar: $" + valor);
            }
            mostrarExito("Salida registrada. Total: $" + valor);
            txtPlacaSalida.clear();
        } catch (VehiculoNoEncontradoException | CampoVacioException e) {
            lblResultadoSalida.setText("");
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onConsultarInternosClick() {
        ArrayList<Vehiculo> internos = parqueaderoController.consultarVehiculosInternos();
        listaInternos.clear();
        for (int i = 0; i < internos.size(); i++) {
            listaInternos.add(internos.get(i).toString());
        }
        if (listaInternos.isEmpty()) {
            mostrarInfo("No hay vehículos dentro del parqueadero.");
        }
    }

    @FXML
    private void onConsultarEspaciosClick() {
        lblResumenEspacios.setText(parqueaderoController.consultarResumenEspacios());
        ArrayList<EspacioParqueadero> libres = parqueaderoController.consultarCeldasLibres();
        listaCeldasLibres.clear();
        for (int i = 0; i < libres.size(); i++) {
            listaCeldasLibres.add(libres.get(i).toString());
        }
    }

    @FXML
    private void onGenerarReporteClick() {
        int horasLimite = parsearEntero(txtHorasLimite.getText(), 4);
        if (horasLimite < 0) {
            horasLimite = 0;
        }
        txtReporte.setText(parqueaderoController.generarReporteCompleto(horasLimite));
    }

    @FXML
    private void onCerrarSesionClick() {
        try {
            Stage stage = NavegadorVistas.obtenerStage(txtPlacaIngreso);
            NavegadorVistas.abrirLogin(stage);
        } catch (IOException e) {
            mostrarError("No se pudo volver al login: " + e.getMessage());
        }
    }
}

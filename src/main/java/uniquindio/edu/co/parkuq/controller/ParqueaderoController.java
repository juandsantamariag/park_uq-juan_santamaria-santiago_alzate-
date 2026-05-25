package uniquindio.edu.co.parkuq.controller;

import uniquindio.edu.co.parkuq.exception.*;
import uniquindio.edu.co.parkuq.model.*;

import java.util.ArrayList;

/**
 * Controller del patrón MVC.
 * Operaciones de negocio vía {@link Parqueadero}; CRUD de entidades vía gestores.
 */
public class ParqueaderoController {

    private static ParqueaderoController instancia;
    private Parqueadero parqueadero;

    private ParqueaderoController() {
        parqueadero = new Parqueadero();
        parqueadero.inicializarDatos();
    }

    public static ParqueaderoController getInstance() {
        if (instancia == null) {
            instancia = new ParqueaderoController();
        }
        return instancia;
    }

    public Empleado validarAcceso(String usuario, String contrasena, RolUsuario rol)
            throws CredencialesInvalidasException {
        return parqueadero.validarAcceso(usuario, contrasena, rol);
    }

    public Vehiculo registrarIngreso(String placa, TipoVehiculo tipo, String nombreConductor, String identificacionConductor)
            throws PlacaDuplicadaException, EspacioNoDisponibleException, CampoVacioException {
        return parqueadero.registrarIngreso(placa, tipo, nombreConductor, identificacionConductor);
    }

    public double registrarSalida(String placa, double descuentoManual)
            throws VehiculoNoEncontradoException, CampoVacioException {
        return parqueadero.registrarSalida(placa, descuentoManual);
    }

    public ArrayList<Vehiculo> consultarVehiculosInternos() {
        return parqueadero.consultarVehiculosInternos();
    }

    public ArrayList<EspacioParqueadero> consultarCeldasLibres() {
        return parqueadero.consultarCeldasLibres();
    }

    public String consultarResumenEspacios() {
        return parqueadero.consultarResumenEspacios();
    }

    public String generarReporteCompleto(int horasLimite) {
        return parqueadero.generarReporteCompleto(horasLimite);
    }

    public GestorVehiculos getGestorVehiculos() {
        return parqueadero.getGestorVehiculos();
    }

    public GestorEspacios getGestorEspacios() {
        return parqueadero.getGestorEspacios();
    }

    public GestorTarifas getGestorTarifas() {
        return parqueadero.getGestorTarifas();
    }

    public GestorUsuarios getGestorUsuarios() {
        return parqueadero.getGestorUsuarios();
    }

    public GestorEmpleados getGestorEmpleados() {
        return parqueadero.getGestorEmpleados();
    }

    public ArrayList<EspacioParqueadero> obtenerEspacios() {
        return parqueadero.getListaEspacios();
    }

    public ArrayList<Tarifa> obtenerTarifas() {
        return parqueadero.getListaTarifas();
    }

    public ArrayList<Usuario> obtenerUsuarios() {
        return parqueadero.getListaUsuarios();
    }
}

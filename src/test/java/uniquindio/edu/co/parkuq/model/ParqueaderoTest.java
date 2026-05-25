package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.exception.*;
import uniquindio.edu.co.parkuq.util.ParqueaderoTestUtil;

import static org.junit.jupiter.api.Assertions.*;

class ParqueaderoTest {

    private Parqueadero parqueadero;

    @BeforeEach
    void setUp() {
        parqueadero = ParqueaderoTestUtil.crearParqueaderoConDatos();
    }

    @Test
    void inicializarDatosCargaEmpleadosEspaciosYUsuarios() {
        assertFalse(parqueadero.getListaEmpleados().isEmpty());
        assertFalse(parqueadero.getListaEspacios().isEmpty());
        assertFalse(parqueadero.getListaTarifas().isEmpty());
        assertFalse(parqueadero.getListaUsuarios().isEmpty());
    }

    @Test
    void validarAccesoAdmin() throws Exception {
        Empleado admin = parqueadero.validarAcceso("admin", "admin123", RolUsuario.ADMINISTRADOR);
        assertEquals("Administrador Sistema", admin.getNombre());
    }

    @Test
    void validarAccesoCredencialesInvalidas() {
        assertThrows(CredencialesInvalidasException.class, () ->
                parqueadero.validarAcceso("admin", "incorrecta", RolUsuario.ADMINISTRADOR));
    }

    @Test
    void registrarIngresoExitoso() throws Exception {
        Vehiculo vehiculo = parqueadero.registrarIngreso("car01", TipoVehiculo.CARRO,
                "Conductor", "9999");
        assertEquals("CAR01", vehiculo.getPlaca());
        assertTrue(vehiculo.estaDentro());
        assertNotNull(vehiculo.getEspacioAsignado());
        assertEquals(1, parqueadero.getTotalIngresos());
        assertEquals(1, parqueadero.getContadorCarros());
    }

    @Test
    void registrarIngresoUsuarioRegistradoAplicaNombreYDescuento() throws Exception {
        Vehiculo vehiculo = parqueadero.registrarIngreso("est01", TipoVehiculo.MOTO,
                "Otro Nombre", "1001");
        assertEquals("Juan Perez", vehiculo.getNombreConductor());
        assertNotNull(vehiculo.getPropietario());
        assertEquals(0.20, vehiculo.getPropietario().obtenerDescuento(), 0.001);
    }

    @Test
    void registrarIngresoPlacaDuplicada() throws Exception {
        parqueadero.registrarIngreso("dup01", TipoVehiculo.BICICLETA, "A", "1");
        assertThrows(PlacaDuplicadaException.class, () ->
                parqueadero.registrarIngreso("dup01", TipoVehiculo.BICICLETA, "B", "2"));
    }

    @Test
    void registrarIngresoCampoVacio() {
        assertThrows(CampoVacioException.class, () ->
                parqueadero.registrarIngreso("", TipoVehiculo.CARRO, "A", "1"));
    }

    @Test
    void registrarSalidaCalculaValor() throws Exception {
        parqueadero.registrarIngreso("sal01", TipoVehiculo.CARRO, "Test", "8888");
        double valor = parqueadero.registrarSalida("sal01", 0);
        assertTrue(valor >= 3000);
        assertEquals(1, parqueadero.getTotalSalidas());
        assertEquals(EstadoVehiculo.SALIO, parqueadero.getGestorVehiculos().buscarVehiculo("SAL01").getEstado());
    }

    @Test
    void registrarSalidaVehiculoNoEncontrado() {
        assertThrows(VehiculoNoEncontradoException.class, () ->
                parqueadero.registrarSalida("NOEXISTE", 0));
    }

    @Test
    void consultarResumenEspacios() {
        String resumen = parqueadero.consultarResumenEspacios();
        assertTrue(resumen.contains("Total de espacios"));
        assertTrue(resumen.contains("Espacios disponibles"));
    }

    @Test
    void generarReporteCompleto() throws Exception {
        parqueadero.registrarIngreso("rep01", TipoVehiculo.MOTO, "Rep", "7777");
        String reporte = parqueadero.generarReporteCompleto(4);
        assertTrue(reporte.contains("REPORTE PARKUQ"));
        assertTrue(reporte.contains("Vehículos ingresados hoy"));
    }

    @Test
    void crudEspacioUsuarioYTarifa() throws Exception {
        parqueadero.getGestorEspacios().crearEspacio(
                new EspacioParqueadero(50, TipoVehiculo.CARRO, EstadoEspacio.DISPONIBLE, "Test 50"));
        assertNotNull(parqueadero.getListaEspacios());

        parqueadero.getGestorUsuarios().crearUsuario("Nuevo User", "9001", TipoUsuario.DOCENTE);
        assertNotNull(parqueadero.getGestorUsuarios().buscarUsuario("9001"));

        parqueadero.getGestorTarifas().crearOActualizarTarifa(TipoVehiculo.CARRO, 3500, 0.05);
        assertEquals(3500, parqueadero.getGestorTarifas().buscarTarifa(TipoVehiculo.CARRO).getValorPorHora());

        parqueadero.getGestorUsuarios().eliminarUsuario("9001");
        assertNull(parqueadero.getGestorUsuarios().buscarUsuario("9001"));
    }

    @Test
    void gettersYSettersParqueadero() {
        parqueadero.setTotalIngresos(5);
        parqueadero.setRecaudoTotal(15000);
        assertEquals(5, parqueadero.getTotalIngresos());
        assertEquals(15000, parqueadero.getRecaudoTotal());
        assertTrue(parqueadero.toString().contains("totalIngresos=5"));
    }
}

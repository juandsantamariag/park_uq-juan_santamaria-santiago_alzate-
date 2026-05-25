package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import static org.junit.jupiter.api.Assertions.*;

class GestorVehiculosTest {

    private GestorVehiculos gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorVehiculos();
    }

    @Test
    void crearYBuscarVehiculo() throws CampoVacioException {
        Vehiculo vehiculo = new Vehiculo("ABC01", TipoVehiculo.CARRO, "Juan", "1001", null);
        gestor.crearVehiculo(vehiculo);

        assertNotNull(gestor.buscarVehiculo("ABC01"));
        assertEquals(1, gestor.listarVehiculos().size());
    }

    @Test
    void buscarVehiculoActivoSoloDentro() throws CampoVacioException {
        Vehiculo vehiculo = new Vehiculo("XYZ01", TipoVehiculo.MOTO, "Ana", "4001", null);
        gestor.crearVehiculo(vehiculo);
        assertNotNull(gestor.buscarVehiculoActivo("XYZ01"));

        vehiculo.setEstado(EstadoVehiculo.SALIO);
        assertNull(gestor.buscarVehiculoActivo("XYZ01"));
    }

    @Test
    void eliminarVehiculo() throws CampoVacioException {
        gestor.crearVehiculo(new Vehiculo("DEL01", TipoVehiculo.CARRO, "X", "1", null));
        gestor.eliminarVehiculo("DEL01");
        assertNull(gestor.buscarVehiculo("DEL01"));
    }

    @Test
    void eliminarInexistenteLanzaExcepcion() {
        assertThrows(CampoVacioException.class, () -> gestor.eliminarVehiculo("NOEXISTE"));
    }

    @Test
    void crearNuloLanzaExcepcion() {
        assertThrows(CampoVacioException.class, () -> gestor.crearVehiculo(null));
    }
}

package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import static org.junit.jupiter.api.Assertions.*;

class GestorEspaciosTest {

    private GestorEspacios gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorEspacios();
    }

    @Test
    void crearBuscarActualizarYEliminarEspacio() throws CampoVacioException {
        gestor.crearEspacio(new EspacioParqueadero(10, TipoVehiculo.CARRO, EstadoEspacio.DISPONIBLE, "A10"));
        assertNotNull(gestor.buscarEspacio(10));
        assertEquals(1, gestor.listarEspaciosDisponibles(TipoVehiculo.CARRO).size());

        gestor.actualizarEspacio(
                new EspacioParqueadero(10, TipoVehiculo.CARRO, EstadoEspacio.FUERA_DE_SERVICIO, "A10-B"));
        assertEquals(EstadoEspacio.FUERA_DE_SERVICIO, gestor.buscarEspacio(10).getEstado());

        gestor.eliminarEspacio(10);
        assertNull(gestor.buscarEspacio(10));
    }

    @Test
    void buscarPrimerEspacioDisponible() throws CampoVacioException {
        gestor.crearEspacio(new EspacioParqueadero(1, TipoVehiculo.MOTO, EstadoEspacio.DISPONIBLE, "M1"));
        gestor.crearEspacio(new EspacioParqueadero(2, TipoVehiculo.MOTO, EstadoEspacio.OCUPADO, "M2"));

        EspacioParqueadero libre = gestor.buscarPrimerEspacioDisponible(TipoVehiculo.MOTO);
        assertNotNull(libre);
        assertEquals(1, libre.getCodigo());
    }

    @Test
    void crearCodigoDuplicadoLanzaExcepcion() throws CampoVacioException {
        gestor.crearEspacio(new EspacioParqueadero(7, TipoVehiculo.CARRO, EstadoEspacio.DISPONIBLE, "X"));
        assertThrows(CampoVacioException.class, () ->
                gestor.crearEspacio(new EspacioParqueadero(7, TipoVehiculo.CARRO, EstadoEspacio.DISPONIBLE, "Y")));
    }
}

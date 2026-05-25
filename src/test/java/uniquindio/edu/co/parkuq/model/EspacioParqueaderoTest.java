package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EspacioParqueaderoTest {

    @Test
    void estaDisponibleYAceptaTipo() {
        EspacioParqueadero espacio = new EspacioParqueadero(1, TipoVehiculo.CARRO,
                EstadoEspacio.DISPONIBLE, "A1");

        assertTrue(espacio.estaDisponible());
        assertTrue(espacio.aceptaTipo(TipoVehiculo.CARRO));
        assertFalse(espacio.aceptaTipo(TipoVehiculo.MOTO));
    }

    @Test
    void asignarVehiculoYToString() {
        EspacioParqueadero espacio = new EspacioParqueadero(5, TipoVehiculo.MOTO,
                EstadoEspacio.OCUPADO, "M1");
        Vehiculo vehiculo = new Vehiculo("MOT01", TipoVehiculo.MOTO, "Ana", "4001", null);
        espacio.setVehiculoAsignado(vehiculo);

        assertEquals("MOT01", espacio.getVehiculoAsignado().getPlaca());
        assertTrue(espacio.toString().contains("codigo=5"));
        assertTrue(espacio.toString().contains("MOT01"));
    }
}

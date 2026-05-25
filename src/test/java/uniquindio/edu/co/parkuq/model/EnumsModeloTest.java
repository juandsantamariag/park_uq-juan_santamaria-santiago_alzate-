package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnumsModeloTest {

    @Test
    void valoresTipoVehiculo() {
        assertEquals(3, TipoVehiculo.values().length);
        assertEquals(TipoVehiculo.CARRO, TipoVehiculo.valueOf("CARRO"));
    }

    @Test
    void valoresEstadoEspacio() {
        assertNotNull(EstadoEspacio.FUERA_DE_SERVICIO);
        assertEquals(EstadoEspacio.DISPONIBLE, EstadoEspacio.valueOf("DISPONIBLE"));
    }

    @Test
    void valoresRolTipoUsuarioYEstadoVehiculo() {
        assertEquals(RolUsuario.ADMINISTRADOR, RolUsuario.valueOf("ADMINISTRADOR"));
        assertEquals(TipoUsuario.VISITANTE, TipoUsuario.valueOf("VISITANTE"));
        assertEquals(4, TipoUsuario.values().length);
        assertEquals(EstadoVehiculo.SALIO, EstadoVehiculo.valueOf("SALIO"));
    }
}

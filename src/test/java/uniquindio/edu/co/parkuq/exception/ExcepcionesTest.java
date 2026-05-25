package uniquindio.edu.co.parkuq.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExcepcionesTest {

    @Test
    void campVacioExceptionMensaje() {
        CampoVacioException ex = new CampoVacioException("Campo requerido");
        assertEquals("Campo requerido", ex.getMessage());
        assertTrue(ex instanceof Exception);
    }

    @Test
    void credencialesInvalidasException() {
        CredencialesInvalidasException ex = new CredencialesInvalidasException("Acceso denegado");
        assertEquals("Acceso denegado", ex.getMessage());
    }

    @Test
    void placaDuplicadaException() {
        PlacaDuplicadaException ex = new PlacaDuplicadaException("Placa repetida");
        assertTrue(ex.getMessage().contains("Placa"));
    }

    @Test
    void espacioNoDisponibleException() {
        EspacioNoDisponibleException ex = new EspacioNoDisponibleException("Sin cupo");
        assertEquals("Sin cupo", ex.getMessage());
    }

    @Test
    void vehiculoNoEncontradoException() {
        VehiculoNoEncontradoException ex = new VehiculoNoEncontradoException("No hallado");
        assertEquals("No hallado", ex.getMessage());
    }
}

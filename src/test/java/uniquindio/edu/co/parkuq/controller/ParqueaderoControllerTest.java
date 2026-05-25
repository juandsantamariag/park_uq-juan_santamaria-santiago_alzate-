package uniquindio.edu.co.parkuq.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.exception.CredencialesInvalidasException;
import uniquindio.edu.co.parkuq.model.*;
import uniquindio.edu.co.parkuq.util.ParqueaderoTestUtil;

import static org.junit.jupiter.api.Assertions.*;

class ParqueaderoControllerTest {

    @BeforeEach
    void setUp() {
        ParqueaderoTestUtil.reiniciarSingletonController();
    }

    @Test
    void getInstanceEsSingleton() {
        ParqueaderoController c1 = ParqueaderoController.getInstance();
        ParqueaderoController c2 = ParqueaderoController.getInstance();
        assertSame(c1, c2);
    }

    @Test
    void validarAccesoOperador() throws Exception {
        ParqueaderoController controller = ParqueaderoController.getInstance();
        Empleado empleado = controller.validarAcceso("operador", "op123", RolUsuario.OPERADOR);
        assertEquals("Operador Parqueadero", empleado.getNombre());
    }

    @Test
    void registrarIngresoYConsultaInternos() throws Exception {
        ParqueaderoController controller = ParqueaderoController.getInstance();
        controller.registrarIngreso("ctrl01", TipoVehiculo.MOTO, "Ctrl", "5555");
        assertEquals(1, controller.consultarVehiculosInternos().size());
    }

    @Test
    void delegarCreacionEspacio() throws Exception {
        ParqueaderoController controller = ParqueaderoController.getInstance();
        int cantidadAntes = controller.obtenerEspacios().size();
        controller.getGestorEspacios().crearEspacio(
                new EspacioParqueadero(88, TipoVehiculo.BICICLETA, EstadoEspacio.DISPONIBLE, "Test 88"));
        assertEquals(cantidadAntes + 1, controller.obtenerEspacios().size());
    }

    @Test
    void credencialesInvalidas() {
        ParqueaderoController controller = ParqueaderoController.getInstance();
        assertThrows(CredencialesInvalidasException.class, () ->
                controller.validarAcceso("admin", "mal", RolUsuario.ADMINISTRADOR));
    }
}

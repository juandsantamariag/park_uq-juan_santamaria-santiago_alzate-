package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.exception.CampoVacioException;
import uniquindio.edu.co.parkuq.exception.CredencialesInvalidasException;

import static org.junit.jupiter.api.Assertions.*;

class GestorEmpleadosTest {

    private GestorEmpleados gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorEmpleados();
    }

    @Test
    void validarAccesoOperador() throws CampoVacioException, CredencialesInvalidasException {
        gestor.crearEmpleado(new Empleado("operador", "op123", RolUsuario.OPERADOR, "Operador"));
        Empleado empleado = gestor.validarAcceso("operador", "op123", RolUsuario.OPERADOR);
        assertNotNull(empleado);
    }

    @Test
    void validarAccesoAdmin() throws CampoVacioException, CredencialesInvalidasException {
        gestor.crearEmpleado(new Empleado("admin", "admin123", RolUsuario.ADMINISTRADOR, "Admin"));
        assertNotNull(gestor.validarAcceso("admin", "admin123", RolUsuario.ADMINISTRADOR));
    }

    @Test
    void actualizarYEliminarEmpleado() throws CampoVacioException {
        gestor.crearEmpleado(new Empleado("user1", "pass1", RolUsuario.OPERADOR, "U1"));
        gestor.actualizarEmpleado(new Empleado("user1", "pass2", RolUsuario.OPERADOR, "U1 Mod"));
        assertEquals("pass2", gestor.buscarEmpleado("user1").getContrasena());

        gestor.eliminarEmpleado("user1");
        assertNull(gestor.buscarEmpleado("user1"));
    }
}

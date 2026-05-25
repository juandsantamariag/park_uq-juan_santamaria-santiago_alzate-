package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmpleadoTest {

    @Test
    void validarCredencialesCorrectas() {
        Empleado empleado = new Empleado("admin", "admin123", RolUsuario.ADMINISTRADOR, "Admin");
        assertTrue(empleado.validarCredenciales("admin", "admin123", RolUsuario.ADMINISTRADOR));
    }

    @Test
    void validarCredencialesIncorrectas() {
        Empleado empleado = new Empleado("operador", "op123", RolUsuario.OPERADOR, "Operador");
        assertFalse(empleado.validarCredenciales("operador", "mala", RolUsuario.OPERADOR));
        assertFalse(empleado.validarCredenciales("operador", "op123", RolUsuario.ADMINISTRADOR));
    }

    @Test
    void toStringNoExponeContrasena() {
        Empleado empleado = new Empleado("admin", "secreto", RolUsuario.ADMINISTRADOR, "Admin");
        String texto = empleado.toString();
        assertFalse(texto.contains("secreto"));
        assertTrue(texto.contains("admin"));
    }
}

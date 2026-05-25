package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void descuentoEstudianteVeintePorCiento() {
        Usuario usuario = new Usuario("Juan", "1001", TipoUsuario.ESTUDIANTE);
        assertEquals(0.20, usuario.obtenerDescuento(), 0.001);
        assertEquals(TipoUsuario.ESTUDIANTE, usuario.getTipoUsuario());
    }

    @Test
    void descuentoDocenteQuincePorCiento() {
        Usuario usuario = new Usuario("Maria", "2001", TipoUsuario.DOCENTE);
        assertEquals(0.15, usuario.obtenerDescuento(), 0.001);
    }

    @Test
    void descuentoAdministrativoDiezPorCiento() {
        Usuario usuario = new Usuario("Carlos", "3001", TipoUsuario.ADMINISTRATIVO);
        assertEquals(0.10, usuario.obtenerDescuento(), 0.001);
    }

    @Test
    void visitanteSinDescuento() {
        Usuario usuario = new Usuario("Ana", "4001", TipoUsuario.VISITANTE);
        assertEquals(0.0, usuario.obtenerDescuento(), 0.001);
    }

    @Test
    void settersUsuario() {
        Usuario usuario = new Usuario("A", "1", TipoUsuario.ESTUDIANTE);
        usuario.setNombre("B");
        usuario.setIdentificacion("2");
        usuario.setTipoUsuario(TipoUsuario.DOCENTE);
        assertEquals("B", usuario.getNombre());
        assertEquals("2", usuario.getIdentificacion());
        assertEquals(TipoUsuario.DOCENTE, usuario.getTipoUsuario());
        assertEquals(0.15, usuario.obtenerDescuento(), 0.001);
    }
}

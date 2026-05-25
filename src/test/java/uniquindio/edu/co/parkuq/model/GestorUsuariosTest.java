package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import static org.junit.jupiter.api.Assertions.*;

class GestorUsuariosTest {

    private GestorUsuarios gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorUsuarios();
    }

    @Test
    void crearYBuscarUsuario() throws CampoVacioException {
        gestor.crearUsuario("Pedro", "5001", TipoUsuario.ESTUDIANTE);
        Usuario usuario = gestor.buscarUsuario("5001");
        assertNotNull(usuario);
        assertEquals("Pedro", usuario.getNombre());
    }

    @Test
    void actualizarYEliminarUsuario() throws CampoVacioException {
        gestor.crearUsuario("Ana", "6001", TipoUsuario.VISITANTE);
        gestor.actualizarUsuario(new Usuario("Ana Maria", "6001", TipoUsuario.VISITANTE));
        assertEquals("Ana Maria", gestor.buscarUsuario("6001").getNombre());

        gestor.eliminarUsuario("6001");
        assertNull(gestor.buscarUsuario("6001"));
    }

    @Test
    void crearDuplicadoLanzaExcepcion() throws CampoVacioException {
        gestor.crearUsuario("A", "7001", TipoUsuario.ESTUDIANTE);
        assertThrows(CampoVacioException.class, () -> gestor.crearUsuario("B", "7001", TipoUsuario.DOCENTE));
    }
}

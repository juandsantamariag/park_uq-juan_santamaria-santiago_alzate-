package uniquindio.edu.co.parkuq.viewcontroller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NavegadorVistasTest {

    @Test
    void rutasFxmlDefinidas() {
        assertTrue(NavegadorVistas.RUTA_LOGIN.contains("login-view.fxml"));
        assertTrue(NavegadorVistas.RUTA_OPERADOR.contains("operador-view.fxml"));
        assertTrue(NavegadorVistas.RUTA_ADMIN.contains("admin-view.fxml"));
    }
}

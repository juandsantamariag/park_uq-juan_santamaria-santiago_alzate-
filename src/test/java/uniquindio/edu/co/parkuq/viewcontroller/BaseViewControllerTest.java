package uniquindio.edu.co.parkuq.viewcontroller;

import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.util.ParqueaderoTestUtil;

import static org.junit.jupiter.api.Assertions.*;

class BaseViewControllerTest {

    private BaseViewControllerPrueba base;

    @BeforeAll
    static void iniciarJavaFX() {
        try {
            Platform.startup(() -> {
            });
        } catch (IllegalStateException e) {
            // JavaFX ya estaba iniciado
        }
    }

    private static class BaseViewControllerPrueba extends BaseViewController {
        public boolean esVacio(String texto) {
            return campoVacio(crearCampo(texto));
        }

        public double parsearD(String texto) {
            return parsearDouble(texto, 0);
        }

        public int parsearI(String texto) {
            return parsearEntero(texto, 0);
        }

        private javafx.scene.control.TextField crearCampo(String valor) {
            javafx.scene.control.TextField campo = new javafx.scene.control.TextField();
            campo.setText(valor);
            return campo;
        }
    }

    @BeforeEach
    void setUp() {
        ParqueaderoTestUtil.reiniciarSingletonController();
        base = new BaseViewControllerPrueba();
        base.inicializarViewController();
    }

    @Test
    void inicializarViewControllerCargaSingleton() {
        assertNotNull(base.parqueaderoController);
    }

    @Test
    void parsearDoubleValidoEInvalido() {
        assertEquals(12.5, base.parsearD("12.5"), 0.001);
        assertEquals(0, base.parsearD("texto"), 0.001);
        assertEquals(0, base.parsearD(""), 0.001);
    }

    @Test
    void parsearEnteroValidoEInvalido() {
        assertEquals(8, base.parsearI("8"));
        assertEquals(0, base.parsearI("abc"));
    }

    @Test
    void campoVacioDetectaBlancos() {
        assertTrue(base.esVacio(""));
        assertTrue(base.esVacio("   "));
        assertFalse(base.esVacio("dato"));
    }
}

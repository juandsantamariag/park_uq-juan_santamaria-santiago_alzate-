package uniquindio.edu.co.parkuq.util;

import uniquindio.edu.co.parkuq.controller.ParqueaderoController;
import uniquindio.edu.co.parkuq.model.*;

import java.lang.reflect.Field;

/**
 * Utilidades compartidas para pruebas unitarias.
 */
public final class ParqueaderoTestUtil {

    private ParqueaderoTestUtil() {
    }

    public static Parqueadero crearParqueaderoConDatos() {
        Parqueadero parqueadero = new Parqueadero();
        parqueadero.inicializarDatos();
        return parqueadero;
    }

    public static Parqueadero crearParqueaderoVacio() {
        return new Parqueadero();
    }

    public static void reiniciarSingletonController() {
        try {
            Field campo = ParqueaderoController.class.getDeclaredField("instancia");
            campo.setAccessible(true);
            campo.set(null, null);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo reiniciar ParqueaderoController", e);
        }
    }

    public static void prepararEspacioYTarifaMoto(Parqueadero parqueadero) throws Exception {
        parqueadero.getGestorTarifas().crearOActualizarTarifa(TipoVehiculo.MOTO, 2000, 0);
        parqueadero.getGestorEspacios().crearEspacio(
                new EspacioParqueadero(99, TipoVehiculo.MOTO, EstadoEspacio.DISPONIBLE, "Prueba M99"));
    }
}

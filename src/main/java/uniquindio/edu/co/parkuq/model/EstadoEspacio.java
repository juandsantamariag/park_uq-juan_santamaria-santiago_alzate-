package uniquindio.edu.co.parkuq.model;

/**
 * Estados posibles de un {@link EspacioParqueadero}.
 *
 * @author ParkUq
 * @version 1.0
 */
public enum EstadoEspacio {

    /** Celda libre para asignar un vehículo. */
    DISPONIBLE,

    /** Celda con un vehículo estacionado. */
    OCUPADO,

    /** Celda no utilizable temporalmente. */
    FUERA_DE_SERVICIO
}

package uniquindio.edu.co.parkuq.model;

/**
 * Indica si un {@link Vehiculo} se encuentra dentro o ya salió del parqueadero.
 *
 * @author ParkUq
 * @version 1.0
 */
public enum EstadoVehiculo {

    /** El vehículo está actualmente en el parqueadero. */
    DENTRO,

    /** El vehículo ya registró salida y pago. */
    SALIO
}

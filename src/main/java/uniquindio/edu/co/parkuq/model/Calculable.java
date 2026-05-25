package uniquindio.edu.co.parkuq.model;

/**
 * Interfaz que define el contrato para calcular el valor a pagar por permanencia.
 * Implementada por {@link Tarifa}.
 *
 * @author ParkUq
 * @version 1.0
 */
public interface Calculable {

    /**
     * Calcula el valor a pagar según horas y descuentos aplicables.
     *
     * @param horas              horas de permanencia
     * @param descuentoAdicional descuento adicional (0.0 a 1.0)
     * @return valor final a pagar después de descuentos
     */
    double calcularTarifa(double horas, double descuentoAdicional);
}

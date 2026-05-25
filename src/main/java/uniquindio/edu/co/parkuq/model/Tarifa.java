package uniquindio.edu.co.parkuq.model;

/**
 * Tarifa por hora asociada a un {@link TipoVehiculo}.
 * Implementa {@link Calculable} para calcular el cobro en la salida.
 *
 * @author ParkUq
 * @version 1.0
 */
public class Tarifa implements Calculable {

    private double valorPorHora;
    private double descuento;
    private TipoVehiculo tipoVehiculo;

    /**
     * @param tipoVehiculo tipo al que aplica la tarifa
     * @param valorPorHora precio por cada hora (debe ser mayor a cero)
     * @param descuento    descuento base de la tarifa (0.0 a 1.0)
     */
    public Tarifa(TipoVehiculo tipoVehiculo, double valorPorHora, double descuento) {
        this.tipoVehiculo = tipoVehiculo;
        this.valorPorHora = valorPorHora;
        this.descuento = descuento;
    }

    public TipoVehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    /** {@inheritDoc} */
    @Override
    public double calcularTarifa(double horas, double descuentoAdicional) {
        double total = getValorPorHora() * horas;
        double descuentoTotal = getDescuento() + descuentoAdicional;
        if (descuentoTotal > 1.0) {
            descuentoTotal = 1.0;
        }
        double valorDescuento = total * descuentoTotal;
        double valorFinal = total - valorDescuento;
        return valorFinal;
    }

    /** @return texto con tipo, valor y descuento */
    @Override
    public String toString() {
        String texto = "Tarifa{tipoVehiculo=" + getTipoVehiculo() + ", valorPorHora=" + getValorPorHora()
                + ", descuento=" + getDescuento() + "}";
        return texto;
    }
}

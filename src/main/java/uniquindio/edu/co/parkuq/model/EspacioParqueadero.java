package uniquindio.edu.co.parkuq.model;

/**
 * Representa una celda o espacio físico del parqueadero.
 * Puede estar disponible, ocupada o fuera de servicio.
 *
 * @author ParkUq
 * @version 1.0
 */
public class EspacioParqueadero {

    private int codigo;
    private String ubicacion;
    private TipoVehiculo tipoEspacio;
    private EstadoEspacio estado;
    private Vehiculo vehiculoAsignado;

    /**
     * @param codigo     número único del espacio
     * @param tipoEspacio tipo de vehículo que admite la celda
     * @param estado     estado inicial
     * @param ubicacion  descripción (piso, sector, etc.)
     */
    public EspacioParqueadero(int codigo, TipoVehiculo tipoEspacio, EstadoEspacio estado, String ubicacion) {
        this.codigo = codigo;
        this.tipoEspacio = tipoEspacio;
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.vehiculoAsignado = null;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public TipoVehiculo getTipoEspacio() {
        return tipoEspacio;
    }

    public void setTipoEspacio(TipoVehiculo tipoEspacio) {
        this.tipoEspacio = tipoEspacio;
    }

    public TipoVehiculo getTipoVehiculo() {
        return tipoEspacio;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoEspacio = tipoVehiculo;
    }

    public EstadoEspacio getEstado() {
        return estado;
    }

    public void setEstado(EstadoEspacio estado) {
        this.estado = estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Vehiculo getVehiculoAsignado() {
        return vehiculoAsignado;
    }

    public void setVehiculoAsignado(Vehiculo vehiculoAsignado) {
        this.vehiculoAsignado = vehiculoAsignado;
    }

    /** @return true si el estado es {@link EstadoEspacio#DISPONIBLE} */
    public boolean estaDisponible() {
        boolean disponible = getEstado() == EstadoEspacio.DISPONIBLE;
        return disponible;
    }

    /**
     * @param tipo tipo de vehículo a validar
     * @return true si el espacio admite ese tipo
     */
    public boolean aceptaTipo(TipoVehiculo tipo) {
        boolean aceptaTipo = getTipoEspacio() == tipo;
        return aceptaTipo;
    }

    /** @return resumen del espacio y placa asignada */
    @Override
    public String toString() {
        String placaVehiculo = "ninguno";
        if (getVehiculoAsignado() != null) {
            placaVehiculo = getVehiculoAsignado().getPlaca();
        }
        String texto = "EspacioParqueadero{codigo=" + getCodigo() + ", ubicacion='" + getUbicacion()
                + "', tipoEspacio=" + getTipoEspacio() + ", estado=" + getEstado()
                + ", vehiculoAsignado=" + placaVehiculo + "}";
        return texto;
    }
}

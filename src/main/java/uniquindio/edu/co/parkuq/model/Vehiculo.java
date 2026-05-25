package uniquindio.edu.co.parkuq.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Entidad que representa un vehículo que ingresa o salió del parqueadero.
 * Guarda datos del conductor, tiempos, valor pagado y relación con {@link EspacioParqueadero}
 * y opcionalmente con {@link Usuario} (descuento).
 *
 * @author ParkUq
 * @version 1.0
 */
public class Vehiculo {

    private String placa;
    private TipoVehiculo tipoVehiculo;
    private String nombreConductor;
    private String identificacionConductor;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSalida;
    private long horasPermanencia;
    private double valorPagado;
    private EstadoVehiculo estado;
    private EspacioParqueadero espacioAsignado;
    private Usuario propietario;

    /**
     * Crea un vehículo en estado {@link EstadoVehiculo#DENTRO}.
     *
     * @param placa                   placa (se normaliza a mayúsculas en {@link Parqueadero})
     * @param tipoVehiculo            tipo del vehículo
     * @param nombreConductor         nombre del conductor
     * @param identificacionConductor documento o código
     * @param propietario             usuario registrado o null si es visitante no afiliado
     */
    public Vehiculo(String placa, TipoVehiculo tipoVehiculo, String nombreConductor,
                    String identificacionConductor, Usuario propietario) {
        this.placa = placa;
        this.tipoVehiculo = tipoVehiculo;
        this.nombreConductor = nombreConductor;
        this.identificacionConductor = identificacionConductor;
        this.propietario = propietario;
        this.estado = EstadoVehiculo.DENTRO;
        this.horasPermanencia = 0;
        this.valorPagado = 0;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public TipoVehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getNombreConductor() {
        return nombreConductor;
    }

    public void setNombreConductor(String nombreConductor) {
        this.nombreConductor = nombreConductor;
    }

    public String getIdentificacionConductor() {
        return identificacionConductor;
    }

    public void setIdentificacionConductor(String identificacionConductor) {
        this.identificacionConductor = identificacionConductor;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalDateTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalDateTime getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(LocalDateTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    public long getHorasPermanencia() {
        return horasPermanencia;
    }

    public void setHorasPermanencia(long horasPermanencia) {
        this.horasPermanencia = horasPermanencia;
    }

    public double getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(double valorPagado) {
        this.valorPagado = valorPagado;
    }

    public EstadoVehiculo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVehiculo estado) {
        this.estado = estado;
    }

    public EspacioParqueadero getEspacioAsignado() {
        return espacioAsignado;
    }

    public void setEspacioAsignado(EspacioParqueadero espacioAsignado) {
        this.espacioAsignado = espacioAsignado;
    }

    public Usuario getPropietario() {
        return propietario;
    }

    public void setPropietario(Usuario propietario) {
        this.propietario = propietario;
    }

    public boolean estaDentro() {
        boolean estaDentro = getEstado() == EstadoVehiculo.DENTRO;
        return estaDentro;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        String celda = "sin asignar";
        if (getEspacioAsignado() != null) {
            celda = String.valueOf(getEspacioAsignado().getCodigo());
        }

        String horaIngreso = "-";
        if (getHoraEntrada() != null) {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            horaIngreso = getHoraEntrada().format(formato);
        }

        String horaSalidaTexto = "-";
        if (getHoraSalida() != null) {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            horaSalidaTexto = getHoraSalida().format(formato);
        }

        String texto = "Placa: " + getPlaca()
                + " | Tipo: " + getTipoVehiculo()
                + " | Conductor: " + getNombreConductor()
                + " | Identificación: " + getIdentificacionConductor()
                + " | Hora ingreso: " + horaIngreso
                + " | Hora salida: " + horaSalidaTexto
                + " | Horas: " + getHorasPermanencia()
                + " | Valor pagado: $" + getValorPagado()
                + " | Celda: " + celda
                + " | Estado: " + getEstado();
        return texto;
    }
}

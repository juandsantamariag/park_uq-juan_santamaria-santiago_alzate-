package uniquindio.edu.co.parkuq.model;

/**
 * Usuario afiliado al parqueadero.
 *
 * @author ParkUq
 * @version 1.0
 */
public class Usuario {

    private String nombre;
    private String identificacion;
    private TipoUsuario tipoUsuario;

    /**
     * @param nombre         nombre completo
     * @param identificacion documento o código institucional
     * @param tipoUsuario    tipo de usuario
     */
    public Usuario(String nombre, String identificacion, TipoUsuario tipoUsuario) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.tipoUsuario = tipoUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    /**
     * @return porcentaje de descuento según {@link #tipoUsuario} (0.0 a 1.0)
     */
    public double obtenerDescuento() {
        double descuento = 0.0;
        if (tipoUsuario == TipoUsuario.ESTUDIANTE) {
            descuento = 0.20;
        } else if (tipoUsuario == TipoUsuario.DOCENTE) {
            descuento = 0.15;
        } else if (tipoUsuario == TipoUsuario.ADMINISTRATIVO) {
            descuento = 0.10;
        } else if (tipoUsuario == TipoUsuario.VISITANTE) {
            descuento = 0.0;
        }
        return descuento;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        String texto = "Usuario{nombre='" + getNombre() + "', identificacion='" + getIdentificacion()
                + "', tipoUsuario=" + getTipoUsuario() + ", descuento=" + obtenerDescuento() + "}";
        return texto;
    }
}

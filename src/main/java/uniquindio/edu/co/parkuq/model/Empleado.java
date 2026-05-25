package uniquindio.edu.co.parkuq.model;

/**
 * Empleado del parqueadero con credenciales de acceso.
 *
 * @author ParkUq
 * @version 1.0
 */
public class Empleado {

    private String usuario;
    private String contrasena;
    private String nombre;
    private RolUsuario rol;

    /**
     * @param usuario    nombre de usuario
     * @param contrasena contraseña
     * @param rol        rol de acceso ({@link RolUsuario})
     * @param nombre     nombre del empleado
     */
    public Empleado(String usuario, String contrasena, RolUsuario rol, String nombre) {
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public void setRol(RolUsuario rol) {
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Verifica usuario, contraseña y rol contra los datos almacenados.
     *
     * @param usuarioIngresado    nombre de usuario ingresado
     * @param contrasenaIngresada contraseña ingresada
     * @param rolEsperado         rol esperado
     * @return true si usuario, contraseña y rol coinciden
     */
    public boolean validarCredenciales(String usuarioIngresado, String contrasenaIngresada, RolUsuario rolEsperado) {
        boolean usuarioCorrecto = getUsuario().equals(usuarioIngresado);
        boolean contrasenaCorrecta = getContrasena().equals(contrasenaIngresada);
        boolean rolCorrecto = getRol() == rolEsperado;
        boolean credencialesValidas = false;
        if (usuarioCorrecto) {
            if (contrasenaCorrecta) {
                if (rolCorrecto) {
                    credencialesValidas = true;
                }
            }
        }
        return credencialesValidas;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        String texto = "Empleado{usuario='" + getUsuario() + "', nombre='" + getNombre() + "', rol=" + getRol() + "}";
        return texto;
    }
}

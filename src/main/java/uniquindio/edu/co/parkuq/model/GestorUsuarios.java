package uniquindio.edu.co.parkuq.model;

import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import java.util.ArrayList;

/**
 * Gestor CRUD de usuarios afiliados.
 *
 * @author ParkUq
 * @version 1.0
 */
public class GestorUsuarios {

    private ArrayList<Usuario> listaUsuarios;

    public GestorUsuarios() {
        listaUsuarios = new ArrayList<>();
    }

    public ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    /** Si la lista es null, asigna una colección vacía. */
    public void setListaUsuarios(ArrayList<Usuario> listaUsuarios) {
        if (listaUsuarios == null) {
            this.listaUsuarios = new ArrayList<>();
        } else {
            this.listaUsuarios = listaUsuarios;
        }
    }

    /**
     * @param usuario usuario a agregar
     * @throws CampoVacioException si los datos no son válidos o la identificación ya existe
     */
    public void crearUsuario(Usuario usuario) throws CampoVacioException {
        if (usuario == null) {
            throw new CampoVacioException("El usuario no puede ser nulo.");
        }
        boolean nombreVacio = true;
        if (usuario.getNombre() != null) {
            if (!usuario.getNombre().trim().isEmpty()) {
                nombreVacio = false;
            }
        }
        if (nombreVacio) {
            throw new CampoVacioException("El nombre no puede estar vacío.");
        }
        boolean identificacionVacia = true;
        if (usuario.getIdentificacion() != null) {
            if (!usuario.getIdentificacion().trim().isEmpty()) {
                identificacionVacia = false;
            }
        }
        if (identificacionVacia) {
            throw new CampoVacioException("La identificación no puede estar vacía.");
        }
        if (usuario.getTipoUsuario() == null) {
            throw new CampoVacioException("El tipo de usuario es obligatorio.");
        }
        Usuario existente = buscarUsuario(usuario.getIdentificacion());
        if (existente != null) {
            throw new CampoVacioException("Ya existe un usuario con la identificación " + usuario.getIdentificacion());
        }
        listaUsuarios.add(usuario);
    }

    /**
     * @param nombre         nombre del usuario
     * @param identificacion identificación única
     * @param tipo           tipo de usuario
     * @throws CampoVacioException si los datos no son válidos
     */
    public void crearUsuario(String nombre, String identificacion, TipoUsuario tipo) throws CampoVacioException {
        crearUsuario(new Usuario(nombre, identificacion, tipo));
    }

    /**
     * @param identificacion documento o código
     * @return usuario o null
     */
    public Usuario buscarUsuario(String identificacion) {
        Usuario usuarioEncontrado = null;
        boolean identificacionValida = false;
        if (identificacion != null) {
            if (!identificacion.trim().isEmpty()) {
                identificacionValida = true;
            }
        }
        if (identificacionValida) {
            for (int i = 0; i < listaUsuarios.size(); i++) {
                if (listaUsuarios.get(i).getIdentificacion().equals(identificacion)) {
                    usuarioEncontrado = listaUsuarios.get(i);
                    break;
                }
            }
        }
        return usuarioEncontrado;
    }

    /** @return todos los usuarios registrados */
    public ArrayList<Usuario> listarUsuarios() {
        return listaUsuarios;
    }

    /**
     * @param usuario datos actualizados (se usa la identificación para localizar el registro)
     * @throws CampoVacioException si no existe el usuario
     */
    public void actualizarUsuario(Usuario usuario) throws CampoVacioException {
        if (usuario == null) {
            throw new CampoVacioException("El usuario no puede ser nulo.");
        }
        Usuario existente = buscarUsuario(usuario.getIdentificacion());
        if (existente == null) {
            throw new CampoVacioException("No se encontró el usuario con identificación " + usuario.getIdentificacion());
        }
        if (usuario.getTipoUsuario() == null) {
            throw new CampoVacioException("El tipo de usuario es obligatorio.");
        }
        existente.setNombre(usuario.getNombre());
        existente.setTipoUsuario(usuario.getTipoUsuario());
    }

    /**
     * @param identificacion identificación del usuario
     * @throws CampoVacioException si no existe
     */
    public void eliminarUsuario(String identificacion) throws CampoVacioException {
        boolean eliminado = false;
        for (int i = 0; i < listaUsuarios.size(); i++) {
            if (listaUsuarios.get(i).getIdentificacion().equals(identificacion)) {
                listaUsuarios.remove(i);
                eliminado = true;
                break;
            }
        }
        if (!eliminado) {
            throw new CampoVacioException("No se encontró el usuario con identificación " + identificacion);
        }
    }
}

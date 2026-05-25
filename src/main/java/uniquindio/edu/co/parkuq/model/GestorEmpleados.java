package uniquindio.edu.co.parkuq.model;

import uniquindio.edu.co.parkuq.exception.CampoVacioException;
import uniquindio.edu.co.parkuq.exception.CredencialesInvalidasException;

import java.util.ArrayList;

/**
 * Gestor CRUD de {@link Empleado}.
 *
 * @author ParkUq
 * @version 1.0
 */
public class GestorEmpleados {

    private ArrayList<Empleado> listaEmpleados;

    public GestorEmpleados() {
        listaEmpleados = new ArrayList<>();
    }

    public ArrayList<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    /** Si la lista es null, asigna una colección vacía. */
    public void setListaEmpleados(ArrayList<Empleado> listaEmpleados) {
        if (listaEmpleados == null) {
            this.listaEmpleados = new ArrayList<>();
        } else {
            this.listaEmpleados = listaEmpleados;
        }
    }

    /**
     * @param empleado empleado a registrar
     * @throws CampoVacioException si es null o el usuario ya existe
     */
    public void crearEmpleado(Empleado empleado) throws CampoVacioException {
        if (empleado == null) {
            throw new CampoVacioException("El empleado no puede ser nulo.");
        }
        Empleado existente = buscarEmpleado(empleado.getUsuario());
        if (existente != null) {
            throw new CampoVacioException("Ya existe un empleado con el usuario " + empleado.getUsuario());
        }
        listaEmpleados.add(empleado);
    }

    /**
     * @param usuario nombre de usuario
     * @return empleado o null
     */
    public Empleado buscarEmpleado(String usuario) {
        Empleado empleadoEncontrado = null;
        for (int i = 0; i < listaEmpleados.size(); i++) {
            if (listaEmpleados.get(i).getUsuario().equals(usuario)) {
                empleadoEncontrado = listaEmpleados.get(i);
                break;
            }
        }
        return empleadoEncontrado;
    }

    /** @return todos los empleados registrados */
    public ArrayList<Empleado> listarEmpleados() {
        return listaEmpleados;
    }

    /**
     * @param empleado datos actualizados (se usa el usuario para localizar el registro)
     * @throws CampoVacioException si no existe el usuario
     */
    public void actualizarEmpleado(Empleado empleado) throws CampoVacioException {
        if (empleado == null) {
            throw new CampoVacioException("El empleado no puede ser nulo.");
        }
        Empleado existente = buscarEmpleado(empleado.getUsuario());
        if (existente == null) {
            throw new CampoVacioException("No se encontró el empleado con usuario " + empleado.getUsuario());
        }
        existente.setContrasena(empleado.getContrasena());
        existente.setRol(empleado.getRol());
        existente.setNombre(empleado.getNombre());
    }

    /**
     * @param usuario nombre de usuario del empleado
     * @throws CampoVacioException si no existe
     */
    public void eliminarEmpleado(String usuario) throws CampoVacioException {
        boolean eliminado = false;
        for (int i = 0; i < listaEmpleados.size(); i++) {
            if (listaEmpleados.get(i).getUsuario().equals(usuario)) {
                listaEmpleados.remove(i);
                eliminado = true;
                break;
            }
        }
        if (!eliminado) {
            throw new CampoVacioException("No se encontró el empleado con usuario " + usuario);
        }
    }

    /**
     * @param usuario     nombre de usuario
     * @param contrasena  contraseña
     * @param rolEsperado rol del empleado
     * @return empleado autenticado
     * @throws CredencialesInvalidasException si las credenciales no son válidas
     */
    public Empleado validarAcceso(String usuario, String contrasena, RolUsuario rolEsperado)
            throws CredencialesInvalidasException {
        boolean encontrado = false;
        Empleado empleadoEncontrado = null;

        for (int i = 0; i < listaEmpleados.size(); i++) {
            Empleado emp = listaEmpleados.get(i);
            if (emp.validarCredenciales(usuario, contrasena, rolEsperado)) {
                encontrado = true;
                empleadoEncontrado = emp;
                break;
            }
        }

        if (!encontrado) {
            throw new CredencialesInvalidasException("Usuario, contraseña o rol incorrectos.");
        }
        return empleadoEncontrado;
    }
}

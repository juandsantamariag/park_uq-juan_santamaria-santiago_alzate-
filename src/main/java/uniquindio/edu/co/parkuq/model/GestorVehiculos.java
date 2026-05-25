package uniquindio.edu.co.parkuq.model;

import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import java.util.ArrayList;

/**
 * Gestor CRUD de la colección de {@link Vehiculo}.
 *
 * @author ParkUq
 * @version 1.0
 */
public class GestorVehiculos {

    private ArrayList<Vehiculo> listaVehiculos;

    public GestorVehiculos() {
        listaVehiculos = new ArrayList<>();
    }

    public ArrayList<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    /** Si la lista es null, asigna una colección vacía. */
    public void setListaVehiculos(ArrayList<Vehiculo> listaVehiculos) {
        if (listaVehiculos == null) {
            this.listaVehiculos = new ArrayList<>();
        } else {
            this.listaVehiculos = listaVehiculos;
        }
    }

    /**
     * @param vehiculo vehículo a agregar
     * @throws CampoVacioException si el parámetro es null
     */
    public void crearVehiculo(Vehiculo vehiculo) throws CampoVacioException {
        if (vehiculo == null) {
            throw new CampoVacioException("El vehículo no puede ser nulo.");
        }
        listaVehiculos.add(vehiculo);
    }

    /**
     * @param placa placa a buscar
     * @return vehículo encontrado o null
     */
    public Vehiculo buscarVehiculo(String placa) {
        Vehiculo vehiculoEncontrado = null;
        for (int i = 0; i < listaVehiculos.size(); i++) {
            if (listaVehiculos.get(i).getPlaca().equals(placa)) {
                vehiculoEncontrado = listaVehiculos.get(i);
                break;
            }
        }
        return vehiculoEncontrado;
    }

    /**
     * @param placa placa del vehículo
     * @return vehículo activo dentro del parqueadero o null
     */
    public Vehiculo buscarVehiculoActivo(String placa) {
        Vehiculo vehiculoEncontrado = null;
        for (int i = 0; i < listaVehiculos.size(); i++) {
            Vehiculo v = listaVehiculos.get(i);
            boolean mismaPlaca = v.getPlaca().equals(placa);
            boolean estaDentro = v.estaDentro();
            if (mismaPlaca) {
                if (estaDentro) {
                    vehiculoEncontrado = v;
                    break;
                }
            }
        }
        return vehiculoEncontrado;
    }

    /** @return todos los vehículos registrados */
    public ArrayList<Vehiculo> listarVehiculos() {
        return listaVehiculos;
    }

    /** @return vehículos con estado {@link EstadoVehiculo#DENTRO} */
    public ArrayList<Vehiculo> listarVehiculosInternos() {
        ArrayList<Vehiculo> internos = new ArrayList<>();
        for (int i = 0; i < listaVehiculos.size(); i++) {
            if (listaVehiculos.get(i).estaDentro()) {
                internos.add(listaVehiculos.get(i));
            }
        }
        return internos;
    }

    /**
     * @param vehiculo vehículo con placa y datos actualizados
     * @throws CampoVacioException si no existe la placa
     */
    public void actualizarVehiculo(Vehiculo vehiculo) throws CampoVacioException {
        if (vehiculo == null) {
            throw new CampoVacioException("El vehículo no puede ser nulo.");
        }
        Vehiculo existente = buscarVehiculo(vehiculo.getPlaca());
        if (existente == null) {
            throw new CampoVacioException("No se encontró el vehículo con placa " + vehiculo.getPlaca());
        }
        existente.setTipoVehiculo(vehiculo.getTipoVehiculo());
        existente.setNombreConductor(vehiculo.getNombreConductor());
        existente.setIdentificacionConductor(vehiculo.getIdentificacionConductor());
        existente.setPropietario(vehiculo.getPropietario());
        existente.setHoraEntrada(vehiculo.getHoraEntrada());
        existente.setHoraSalida(vehiculo.getHoraSalida());
        existente.setEspacioAsignado(vehiculo.getEspacioAsignado());
        existente.setEstado(vehiculo.getEstado());
    }

    /**
     * @param placa placa del vehículo a eliminar
     * @throws CampoVacioException si no se encuentra
     */
    public void eliminarVehiculo(String placa) throws CampoVacioException {
        boolean eliminado = false;
        for (int i = 0; i < listaVehiculos.size(); i++) {
            if (listaVehiculos.get(i).getPlaca().equals(placa)) {
                listaVehiculos.remove(i);
                eliminado = true;
                break;
            }
        }
        if (!eliminado) {
            throw new CampoVacioException("No se encontró el vehículo con placa " + placa);
        }
    }
}

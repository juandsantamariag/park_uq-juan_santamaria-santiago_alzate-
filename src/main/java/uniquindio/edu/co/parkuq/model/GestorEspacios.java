package uniquindio.edu.co.parkuq.model;

import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import java.util.ArrayList;

/**
 * Gestor CRUD de {@link EspacioParqueadero}.
 *
 * @author ParkUq
 * @version 1.0
 */
public class GestorEspacios {

    private ArrayList<EspacioParqueadero> listaEspacios;

    public GestorEspacios() {
        listaEspacios = new ArrayList<>();
    }

    public ArrayList<EspacioParqueadero> getListaEspacios() {
        return listaEspacios;
    }

    /** Si la lista es null, asigna una colección vacía. */
    public void setListaEspacios(ArrayList<EspacioParqueadero> listaEspacios) {
        if (listaEspacios == null) {
            this.listaEspacios = new ArrayList<>();
        } else {
            this.listaEspacios = listaEspacios;
        }
    }

    /**
     * @param espacio espacio a registrar
     * @throws CampoVacioException si es null o el código ya existe
     */
    public void crearEspacio(EspacioParqueadero espacio) throws CampoVacioException {
        if (espacio == null) {
            throw new CampoVacioException("El espacio no puede ser nulo.");
        }
        boolean ubicacionVacia = true;
        if (espacio.getUbicacion() != null) {
            if (!espacio.getUbicacion().trim().isEmpty()) {
                ubicacionVacia = false;
            }
        }
        if (ubicacionVacia) {
            throw new CampoVacioException("La ubicación no puede estar vacía.");
        }
        EspacioParqueadero existente = buscarEspacio(espacio.getCodigo());
        if (existente != null) {
            throw new CampoVacioException("Ya existe un espacio con el código " + espacio.getCodigo());
        }
        listaEspacios.add(espacio);
    }

    /**
     * @param codigo código del espacio
     * @return espacio o null
     */
    public EspacioParqueadero buscarEspacio(int codigo) {
        EspacioParqueadero espacioEncontrado = null;
        for (int i = 0; i < listaEspacios.size(); i++) {
            if (listaEspacios.get(i).getCodigo() == codigo) {
                espacioEncontrado = listaEspacios.get(i);
                break;
            }
        }
        return espacioEncontrado;
    }

    /** @return todos los espacios registrados */
    public ArrayList<EspacioParqueadero> listarEspacios() {
        return listaEspacios;
    }

    /**
     * @param tipo tipo de vehículo
     * @return espacios disponibles de ese tipo
     */
    public ArrayList<EspacioParqueadero> listarEspaciosDisponibles(TipoVehiculo tipo) {
        ArrayList<EspacioParqueadero> disponibles = new ArrayList<>();
        for (int i = 0; i < listaEspacios.size(); i++) {
            EspacioParqueadero esp = listaEspacios.get(i);
            boolean mismoTipo = esp.getTipoVehiculo() == tipo;
            boolean estaDisponible = esp.getEstado() == EstadoEspacio.DISPONIBLE;
            if (mismoTipo) {
                if (estaDisponible) {
                    disponibles.add(esp);
                }
            }
        }
        return disponibles;
    }

    /** @return espacios en estado DISPONIBLE */
    public ArrayList<EspacioParqueadero> listarEspaciosLibres() {
        ArrayList<EspacioParqueadero> libres = new ArrayList<>();
        for (int i = 0; i < listaEspacios.size(); i++) {
            if (listaEspacios.get(i).getEstado() == EstadoEspacio.DISPONIBLE) {
                libres.add(listaEspacios.get(i));
            }
        }
        return libres;
    }

    /**
     * @param tipo tipo de vehículo
     * @return primer espacio disponible del tipo o null
     */
    public EspacioParqueadero buscarPrimerEspacioDisponible(TipoVehiculo tipo) {
        EspacioParqueadero espacioEncontrado = null;
        for (int i = 0; i < listaEspacios.size(); i++) {
            EspacioParqueadero esp = listaEspacios.get(i);
            boolean mismoTipo = esp.getTipoVehiculo() == tipo;
            boolean estaDisponible = esp.getEstado() == EstadoEspacio.DISPONIBLE;
            if (mismoTipo) {
                if (estaDisponible) {
                    espacioEncontrado = esp;
                    break;
                }
            }
        }
        return espacioEncontrado;
    }

    /**
     * @param espacio datos actualizados (se usa el código para localizar el registro)
     * @throws CampoVacioException si el código no existe
     */
    public void actualizarEspacio(EspacioParqueadero espacio) throws CampoVacioException {
        if (espacio == null) {
            throw new CampoVacioException("El espacio no puede ser nulo.");
        }
        EspacioParqueadero existente = buscarEspacio(espacio.getCodigo());
        if (existente == null) {
            throw new CampoVacioException("No se encontró el espacio con código " + espacio.getCodigo());
        }
        existente.setTipoVehiculo(espacio.getTipoVehiculo());
        existente.setEstado(espacio.getEstado());
        existente.setUbicacion(espacio.getUbicacion());
    }

    /**
     * @param codigo código del espacio
     * @throws CampoVacioException si no existe o está ocupado
     */
    public void eliminarEspacio(int codigo) throws CampoVacioException {
        boolean eliminado = false;
        for (int i = 0; i < listaEspacios.size(); i++) {
            if (listaEspacios.get(i).getCodigo() == codigo) {
                if (listaEspacios.get(i).getEstado() == EstadoEspacio.OCUPADO) {
                    throw new CampoVacioException("No se puede eliminar un espacio ocupado.");
                }
                listaEspacios.remove(i);
                eliminado = true;
                break;
            }
        }
        if (!eliminado) {
            throw new CampoVacioException("No se encontró el espacio con código " + codigo);
        }
    }
}

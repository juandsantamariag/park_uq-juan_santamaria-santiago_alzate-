package uniquindio.edu.co.parkuq.model;

import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import java.util.ArrayList;

/**
 * Gestor CRUD de {@link Tarifa} por {@link TipoVehiculo}.
 *
 * @author ParkUq
 * @version 1.0
 */
public class GestorTarifas {

    private ArrayList<Tarifa> listaTarifas;

    public GestorTarifas() {
        listaTarifas = new ArrayList<>();
    }

    public ArrayList<Tarifa> getListaTarifas() {
        return listaTarifas;
    }

    /** Si la lista es null, asigna una colección vacía. */
    public void setListaTarifas(ArrayList<Tarifa> listaTarifas) {
        if (listaTarifas == null) {
            this.listaTarifas = new ArrayList<>();
        } else {
            this.listaTarifas = listaTarifas;
        }
    }

    /**
     * @param tarifa tarifa a crear
     * @throws CampoVacioException si los datos no son válidos o el tipo ya existe
     */
    public void crearTarifa(Tarifa tarifa) throws CampoVacioException {
        if (tarifa == null) {
            throw new CampoVacioException("La tarifa no puede ser nula.");
        }
        if (tarifa.getValorPorHora() <= 0) {
            throw new CampoVacioException("El valor por hora debe ser mayor a cero.");
        }
        Tarifa existente = buscarTarifa(tarifa.getTipoVehiculo());
        if (existente != null) {
            throw new CampoVacioException("Ya existe una tarifa para el tipo " + tarifa.getTipoVehiculo());
        }
        listaTarifas.add(tarifa);
    }

    /**
     * @param tipo tipo de vehículo
     * @return tarifa o null
     */
    public Tarifa buscarTarifa(TipoVehiculo tipo) {
        Tarifa tarifaEncontrada = null;
        for (int i = 0; i < listaTarifas.size(); i++) {
            if (listaTarifas.get(i).getTipoVehiculo() == tipo) {
                tarifaEncontrada = listaTarifas.get(i);
                break;
            }
        }
        return tarifaEncontrada;
    }

    /** @return todas las tarifas registradas */
    public ArrayList<Tarifa> listarTarifas() {
        return listaTarifas;
    }

    /**
     * @param tarifa datos de la tarifa a actualizar
     * @throws CampoVacioException si no existe o los valores son inválidos
     */
    public void actualizarTarifa(Tarifa tarifa) throws CampoVacioException {
        if (tarifa == null) {
            throw new CampoVacioException("La tarifa no puede ser nula.");
        }
        if (tarifa.getValorPorHora() <= 0) {
            throw new CampoVacioException("El valor por hora debe ser mayor a cero.");
        }
        boolean descuentoInvalido = false;
        if (tarifa.getDescuento() < 0) {
            descuentoInvalido = true;
        }
        if (tarifa.getDescuento() > 1) {
            descuentoInvalido = true;
        }
        if (descuentoInvalido) {
            throw new CampoVacioException("El descuento debe estar entre 0 y 1.");
        }
        Tarifa existente = buscarTarifa(tarifa.getTipoVehiculo());
        if (existente == null) {
            throw new CampoVacioException("No se encontró tarifa para el tipo " + tarifa.getTipoVehiculo());
        }
        existente.setValorPorHora(tarifa.getValorPorHora());
        existente.setDescuento(tarifa.getDescuento());
    }

    /**
     * Crea la tarifa si no existe; si ya existe, la actualiza.
     *
     * @param tipo          tipo de vehículo
     * @param valorPorHora  valor por hora
     * @param descuento     descuento (0.0 a 1.0)
     */
    public void crearOActualizarTarifa(TipoVehiculo tipo, double valorPorHora, double descuento)
            throws CampoVacioException {
        Tarifa tarifa = new Tarifa(tipo, valorPorHora, descuento);
        Tarifa existente = buscarTarifa(tipo);
        if (existente != null) {
            actualizarTarifa(tarifa);
        } else {
            crearTarifa(tarifa);
        }
    }

    /**
     * @param tipo tipo de vehículo
     * @throws CampoVacioException si no existe tarifa para el tipo
     */
    public void eliminarTarifa(TipoVehiculo tipo) throws CampoVacioException {
        boolean eliminado = false;
        for (int i = 0; i < listaTarifas.size(); i++) {
            if (listaTarifas.get(i).getTipoVehiculo() == tipo) {
                listaTarifas.remove(i);
                eliminado = true;
                break;
            }
        }
        if (!eliminado) {
            throw new CampoVacioException("No se encontró tarifa para el tipo " + tipo);
        }
    }
}

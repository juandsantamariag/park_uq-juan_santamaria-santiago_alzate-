package uniquindio.edu.co.parkuq.model;

import uniquindio.edu.co.parkuq.exception.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

/**
 * Lógica de negocio del parqueadero (ingreso, salida, reportes, contadores).
 * El CRUD de cada entidad está en su gestor ({@link GestorVehiculos}, {@link GestorEspacios}, etc.).
 *
 * @author ParkUq
 * @version 1.0
 */
public class Parqueadero {

    // --- Atributos ---
    private int totalIngresos;
    private int totalSalidas;
    private double recaudoTotal;
    private int contadorCarros;
    private int contadorMotos;
    private int contadorBicicletas;

    // --- Relaciones con otras clases (uno cada gestor) ---
    private GestorVehiculos gestorVehiculos;
    private GestorEspacios gestorEspacios;
    private GestorTarifas gestorTarifas;
    private GestorUsuarios gestorUsuarios;
    private GestorEmpleados gestorEmpleados;

    /** Inicializa gestores y contadores en cero. */
    public Parqueadero() {
        gestorVehiculos = new GestorVehiculos();
        gestorEspacios = new GestorEspacios();
        gestorTarifas = new GestorTarifas();
        gestorUsuarios = new GestorUsuarios();
        gestorEmpleados = new GestorEmpleados();
        totalIngresos = 0;
        totalSalidas = 0;
        recaudoTotal = 0;
        contadorCarros = 0;
        contadorMotos = 0;
        contadorBicicletas = 0;
    }

    // --- Getters y Setters ---
    public int getTotalIngresos() {
        return totalIngresos;
    }

    public void setTotalIngresos(int totalIngresos) {
        this.totalIngresos = totalIngresos;
    }

    public int getTotalSalidas() {
        return totalSalidas;
    }

    public void setTotalSalidas(int totalSalidas) {
        this.totalSalidas = totalSalidas;
    }

    public double getRecaudoTotal() {
        return recaudoTotal;
    }

    public void setRecaudoTotal(double recaudoTotal) {
        this.recaudoTotal = recaudoTotal;
    }

    public int getContadorCarros() {
        return contadorCarros;
    }

    public void setContadorCarros(int contadorCarros) {
        this.contadorCarros = contadorCarros;
    }

    public int getContadorMotos() {
        return contadorMotos;
    }

    public void setContadorMotos(int contadorMotos) {
        this.contadorMotos = contadorMotos;
    }

    public int getContadorBicicletas() {
        return contadorBicicletas;
    }

    public void setContadorBicicletas(int contadorBicicletas) {
        this.contadorBicicletas = contadorBicicletas;
    }

    public void setGestorVehiculos(GestorVehiculos gestorVehiculos) {
        this.gestorVehiculos = gestorVehiculos;
    }

    public void setGestorEspacios(GestorEspacios gestorEspacios) {
        this.gestorEspacios = gestorEspacios;
    }

    public void setGestorTarifas(GestorTarifas gestorTarifas) {
        this.gestorTarifas = gestorTarifas;
    }

    public void setGestorUsuarios(GestorUsuarios gestorUsuarios) {
        this.gestorUsuarios = gestorUsuarios;
    }

    public void setGestorEmpleados(GestorEmpleados gestorEmpleados) {
        this.gestorEmpleados = gestorEmpleados;
    }

    public GestorVehiculos getGestorVehiculos() {
        return gestorVehiculos;
    }

    public GestorEspacios getGestorEspacios() {
        return gestorEspacios;
    }

    public GestorTarifas getGestorTarifas() {
        return gestorTarifas;
    }

    public GestorUsuarios getGestorUsuarios() {
        return gestorUsuarios;
    }

    public GestorEmpleados getGestorEmpleados() {
        return gestorEmpleados;
    }

    public ArrayList<Vehiculo> getListaVehiculos() {
        return gestorVehiculos.getListaVehiculos();
    }

    public ArrayList<EspacioParqueadero> getListaEspacios() {
        return gestorEspacios.getListaEspacios();
    }

    public ArrayList<Tarifa> getListaTarifas() {
        return gestorTarifas.getListaTarifas();
    }

    public ArrayList<Usuario> getListaUsuarios() {
        return gestorUsuarios.getListaUsuarios();
    }

    public ArrayList<Empleado> getListaEmpleados() {
        return gestorEmpleados.getListaEmpleados();
    }

    // --- Métodos de la clase ---

    /** Carga datos iniciales de empleados, tarifas, espacios y usuarios. */
    public void inicializarDatos() {
        try {
            gestorEmpleados.crearEmpleado(new Empleado("admin", "admin123", RolUsuario.ADMINISTRADOR, "Administrador Sistema"));
            gestorEmpleados.crearEmpleado(new Empleado("operador", "op123", RolUsuario.OPERADOR, "Operador Parqueadero"));

            gestorTarifas.crearTarifa(new Tarifa(TipoVehiculo.CARRO, 3000, 0));
            gestorTarifas.crearTarifa(new Tarifa(TipoVehiculo.MOTO, 1500, 0));
            gestorTarifas.crearTarifa(new Tarifa(TipoVehiculo.BICICLETA, 800, 0));

            gestorEspacios.crearEspacio(new EspacioParqueadero(1, TipoVehiculo.CARRO, EstadoEspacio.DISPONIBLE, "Piso 1 - A1"));
            gestorEspacios.crearEspacio(new EspacioParqueadero(2, TipoVehiculo.CARRO, EstadoEspacio.DISPONIBLE, "Piso 1 - A2"));
            gestorEspacios.crearEspacio(new EspacioParqueadero(3, TipoVehiculo.MOTO, EstadoEspacio.DISPONIBLE, "Piso 1 - M1"));
            gestorEspacios.crearEspacio(new EspacioParqueadero(4, TipoVehiculo.MOTO, EstadoEspacio.DISPONIBLE, "Piso 1 - M2"));
            gestorEspacios.crearEspacio(new EspacioParqueadero(5, TipoVehiculo.BICICLETA, EstadoEspacio.DISPONIBLE, "Piso 2 - B1"));
            gestorEspacios.crearEspacio(new EspacioParqueadero(6, TipoVehiculo.BICICLETA, EstadoEspacio.DISPONIBLE, "Piso 2 - B2"));

            gestorUsuarios.crearUsuario("Juan Perez", "1001", TipoUsuario.ESTUDIANTE);
            gestorUsuarios.crearUsuario("Maria Lopez", "2001", TipoUsuario.DOCENTE);
            gestorUsuarios.crearUsuario("Carlos Ruiz", "3001", TipoUsuario.ADMINISTRATIVO);
            gestorUsuarios.crearUsuario("Ana Gomez", "4001", TipoUsuario.VISITANTE);
        } catch (CampoVacioException e) {
            System.out.println("Error al inicializar datos: " + e.getMessage());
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
        Empleado empleado = gestorEmpleados.validarAcceso(usuario, contrasena, rolEsperado);
        return empleado;
    }

    /**
     * @param placa                   placa del vehículo
     * @param tipo                    tipo de vehículo
     * @param nombreConductor         nombre del conductor
     * @param identificacionConductor identificación del conductor
     * @return vehículo registrado
     * @throws PlacaDuplicadaException      si la placa ya está dentro del parqueadero
     * @throws EspacioNoDisponibleException si no hay espacio disponible
     * @throws CampoVacioException          si faltan datos obligatorios
     */
    public Vehiculo registrarIngreso(String placa, TipoVehiculo tipo, String nombreConductor, String identificacionConductor)
            throws PlacaDuplicadaException, EspacioNoDisponibleException, CampoVacioException {

        boolean placaVacia = true;
        if (placa != null) {
            if (!placa.trim().isEmpty()) {
                placaVacia = false;
            }
        }
        if (placaVacia) {
            throw new CampoVacioException("La placa no puede estar vacía.");
        }
        if (tipo == null) {
            throw new CampoVacioException("Debe seleccionar el tipo de vehículo.");
        }
        boolean nombreVacio = true;
        if (nombreConductor != null) {
            if (!nombreConductor.trim().isEmpty()) {
                nombreVacio = false;
            }
        }
        if (nombreVacio) {
            throw new CampoVacioException("El nombre del conductor no puede estar vacío.");
        }
        boolean identificacionVacia = true;
        if (identificacionConductor != null) {
            if (!identificacionConductor.trim().isEmpty()) {
                identificacionVacia = false;
            }
        }
        if (identificacionVacia) {
            throw new CampoVacioException("La identificación del conductor no puede estar vacía.");
        }

        String placaFinal = placa.toUpperCase();
        Vehiculo existente = gestorVehiculos.buscarVehiculoActivo(placaFinal);
        if (existente != null) {
            throw new PlacaDuplicadaException("Ya existe un vehículo con la placa " + placa + " dentro del parqueadero.");
        }

        EspacioParqueadero espacioLibre = gestorEspacios.buscarPrimerEspacioDisponible(tipo);
        if (espacioLibre == null) {
            throw new EspacioNoDisponibleException("No hay espacios disponibles para vehículos tipo " + tipo);
        }

        Usuario propietario = gestorUsuarios.buscarUsuario(identificacionConductor.trim());
        if (propietario != null) {
            nombreConductor = propietario.getNombre();
        }

        Vehiculo vehiculo = new Vehiculo(placaFinal, tipo, nombreConductor.trim(),
                identificacionConductor.trim(), propietario);
        vehiculo.setHoraEntrada(LocalDateTime.now());
        vehiculo.setEspacioAsignado(espacioLibre);
        vehiculo.setEstado(EstadoVehiculo.DENTRO);

        espacioLibre.setEstado(EstadoEspacio.OCUPADO);
        espacioLibre.setVehiculoAsignado(vehiculo);
        gestorVehiculos.crearVehiculo(vehiculo);
        setTotalIngresos(getTotalIngresos() + 1);

        if (tipo == TipoVehiculo.CARRO) {
            setContadorCarros(getContadorCarros() + 1);
        } else if (tipo == TipoVehiculo.MOTO) {
            setContadorMotos(getContadorMotos() + 1);
        } else if (tipo == TipoVehiculo.BICICLETA) {
            setContadorBicicletas(getContadorBicicletas() + 1);
        }

        return vehiculo;
    }

    /**
     * @param placa           placa del vehículo
     * @param descuentoManual descuento adicional (0.0 a 1.0)
     * @return valor cobrado
     * @throws VehiculoNoEncontradoException si no existe vehículo activo con esa placa
     * @throws CampoVacioException          si la placa es inválida
     */
    public double registrarSalida(String placa, double descuentoManual)
            throws VehiculoNoEncontradoException, CampoVacioException {

        boolean placaVacia = true;
        if (placa != null) {
            if (!placa.trim().isEmpty()) {
                placaVacia = false;
            }
        }
        if (placaVacia) {
            throw new CampoVacioException("La placa no puede estar vacía.");
        }

        Vehiculo vehiculo = gestorVehiculos.buscarVehiculoActivo(placa.toUpperCase());
        if (vehiculo == null) {
            throw new VehiculoNoEncontradoException("No se encontró un vehículo activo con la placa " + placa
                    + ". Verifique que el vehículo haya ingresado al parqueadero.");
        }

        LocalDateTime horaSalida = LocalDateTime.now();
        vehiculo.setHoraSalida(horaSalida);

        long horas = ChronoUnit.HOURS.between(vehiculo.getHoraEntrada(), horaSalida);
        if (horas < 1) {
            horas = 1;
        }
        vehiculo.setHorasPermanencia(horas);

        double descuentoUsuario = 0;
        if (vehiculo.getPropietario() != null) {
            descuentoUsuario = vehiculo.getPropietario().obtenerDescuento();
        }

        double descuentoTotal = descuentoUsuario + descuentoManual;
        if (descuentoTotal > 1.0) {
            descuentoTotal = 1.0;
        }

        Tarifa tarifa = gestorTarifas.buscarTarifa(vehiculo.getTipoVehiculo());
        double valorPagar = 0;
        if (tarifa != null) {
            valorPagar = tarifa.calcularTarifa(horas, descuentoTotal);
        }

        vehiculo.setValorPagado(valorPagar);
        vehiculo.setEstado(EstadoVehiculo.SALIO);

        if (vehiculo.getEspacioAsignado() != null) {
            vehiculo.getEspacioAsignado().setEstado(EstadoEspacio.DISPONIBLE);
            vehiculo.getEspacioAsignado().setVehiculoAsignado(null);
        }

        setTotalSalidas(getTotalSalidas() + 1);
        setRecaudoTotal(getRecaudoTotal() + valorPagar);

        return valorPagar;
    }

    /** @return vehículos actualmente dentro del parqueadero */
    public ArrayList<Vehiculo> consultarVehiculosInternos() {
        ArrayList<Vehiculo> internos = gestorVehiculos.listarVehiculosInternos();
        return internos;
    }

    /** @return espacios en estado {@link EstadoEspacio#DISPONIBLE} */
    public ArrayList<EspacioParqueadero> consultarCeldasLibres() {
        ArrayList<EspacioParqueadero> libres = gestorEspacios.listarEspaciosLibres();
        return libres;
    }

    /**
     * @return texto con totales de espacios ocupados, disponibles y fuera de servicio
     */
    public String consultarResumenEspacios() {
        ArrayList<EspacioParqueadero> espacios = gestorEspacios.listarEspacios();
        int total = espacios.size();
        int ocupados = 0;
        int disponibles = 0;
        int fueraDeServicio = 0;

        for (int i = 0; i < espacios.size(); i++) {
            EstadoEspacio estado = espacios.get(i).getEstado();
            if (estado == EstadoEspacio.DISPONIBLE) {
                disponibles++;
            } else if (estado == EstadoEspacio.OCUPADO) {
                ocupados++;
            } else if (estado == EstadoEspacio.FUERA_DE_SERVICIO) {
                fueraDeServicio++;
            }
        }

        StringBuilder resumen = new StringBuilder();
        resumen.append("=== RESUMEN DE ESPACIOS ===\n");
        resumen.append("Total de espacios: ").append(total).append("\n");
        resumen.append("Espacios ocupados: ").append(ocupados).append("\n");
        resumen.append("Espacios disponibles: ").append(disponibles).append("\n");
        resumen.append("Fuera de servicio: ").append(fueraDeServicio).append("\n");
        String textoResumen = resumen.toString();
        return textoResumen;
    }

    /**
     * @param horasLimite horas mínimas para incluir vehículos en el detalle (0 omite el filtro)
     * @return reporte del día en texto plano
     */
    public String generarReporteCompleto(int horasLimite) {
        LocalDate hoy = LocalDate.now();
        ArrayList<Vehiculo> todos = gestorVehiculos.listarVehiculos();

        int ingresosHoy = 0;
        double recaudoHoy = 0;
        long totalHorasSalidosHoy = 0;
        int cantidadSalidosHoy = 0;
        ArrayList<Vehiculo> superanLimite = new ArrayList<>();

        for (int i = 0; i < todos.size(); i++) {
            Vehiculo v = todos.get(i);

            boolean tieneEntradaHoy = false;
            if (v.getHoraEntrada() != null) {
                if (v.getHoraEntrada().toLocalDate().equals(hoy)) {
                    tieneEntradaHoy = true;
                }
            }
            if (tieneEntradaHoy) {
                ingresosHoy++;
            }

            boolean tieneSalidaHoy = false;
            if (v.getHoraSalida() != null) {
                if (v.getHoraSalida().toLocalDate().equals(hoy)) {
                    tieneSalidaHoy = true;
                }
            }
            if (tieneSalidaHoy) {
                recaudoHoy = recaudoHoy + v.getValorPagado();
                totalHorasSalidosHoy = totalHorasSalidosHoy + v.getHorasPermanencia();
                cantidadSalidosHoy++;
            }

            long horasActuales = 0;
            boolean vehiculoDentro = v.estaDentro();
            if (vehiculoDentro) {
                if (v.getHoraEntrada() != null) {
                    horasActuales = ChronoUnit.HOURS.between(v.getHoraEntrada(), LocalDateTime.now());
                    if (horasActuales < 1) {
                        horasActuales = 1;
                    }
                }
            } else {
                if (v.getHorasPermanencia() > 0) {
                    horasActuales = v.getHorasPermanencia();
                }
            }

            boolean superaLimite = false;
            if (horasActuales >= horasLimite) {
                if (horasLimite > 0) {
                    superaLimite = true;
                }
            }
            if (superaLimite) {
                superanLimite.add(v);
            }
        }

        double promedioHoras = 0;
        if (cantidadSalidosHoy > 0) {
            promedioHoras = (double) totalHorasSalidosHoy / cantidadSalidosHoy;
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE PARKUQ - ").append(hoy).append(" ===\n\n");
        reporte.append(consultarResumenEspacios()).append("\n");
        reporte.append("--- Actividad del día ---\n");
        reporte.append("Vehículos ingresados hoy: ").append(ingresosHoy).append("\n");
        reporte.append("Ingresos generados hoy: $").append(recaudoHoy).append("\n");
        reporte.append("Tiempo promedio de permanencia (salidas hoy): ")
                .append(String.format("%.2f", promedioHoras)).append(" horas\n");
        reporte.append("\n--- Totales históricos (sesión) ---\n");
        reporte.append("Total ingresos: ").append(getTotalIngresos()).append("\n");
        reporte.append("Total salidas: ").append(getTotalSalidas()).append("\n");
        reporte.append("Recaudo total: $").append(getRecaudoTotal()).append("\n");
        reporte.append("Vehículos dentro ahora: ").append(gestorVehiculos.listarVehiculosInternos().size()).append("\n");

        reporte.append("\n--- Vehículos con más de ").append(horasLimite).append(" horas ---\n");
        if (superanLimite.isEmpty()) {
            reporte.append("Ningún vehículo supera el tiempo indicado.\n");
        } else {
            for (int i = 0; i < superanLimite.size(); i++) {
                Vehiculo v = superanLimite.get(i);
                reporte.append(v.getPlaca()).append(" | ").append(v.getNombreConductor());
                reporte.append(" | Estado: ").append(v.getEstado()).append("\n");
            }
        }

        String textoReporte = reporte.toString();
        return textoReporte;
    }

    /** @return reporte del día sin filtro por horas */
    public String generarReporteBasico() {
        String reporte = generarReporteCompleto(0);
        return reporte;
    }

    /** @return resumen de contadores de la sesión */
    @Override
    public String toString() {
        String texto = "Parqueadero{totalIngresos=" + getTotalIngresos() + ", totalSalidas=" + getTotalSalidas()
                + ", recaudoTotal=" + getRecaudoTotal() + ", contadorCarros=" + getContadorCarros()
                + ", contadorMotos=" + getContadorMotos() + ", contadorBicicletas=" + getContadorBicicletas() + "}";
        return texto;
    }
}

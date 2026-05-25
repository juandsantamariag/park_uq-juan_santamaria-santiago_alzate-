package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoTest {

    private Vehiculo vehiculo;

    @BeforeEach
    void setUp() {
        vehiculo = new Vehiculo("abc123", TipoVehiculo.CARRO, "Juan", "1001", null);
    }

    @Test
    void constructorInicializaEstadoDentro() {
        assertEquals(EstadoVehiculo.DENTRO, vehiculo.getEstado());
        assertTrue(vehiculo.estaDentro());
        assertEquals(0, vehiculo.getHorasPermanencia());
        assertEquals(0.0, vehiculo.getValorPagado());
    }

    @Test
    void gettersYSetters() {
        vehiculo.setPlaca("XYZ99");
        vehiculo.setTipoVehiculo(TipoVehiculo.MOTO);
        vehiculo.setNombreConductor("Maria");
        vehiculo.setIdentificacionConductor("2001");
        LocalDateTime entrada = LocalDateTime.of(2026, 5, 18, 10, 0);
        vehiculo.setHoraEntrada(entrada);
        vehiculo.setHorasPermanencia(3);
        vehiculo.setValorPagado(4500);

        assertEquals("XYZ99", vehiculo.getPlaca());
        assertEquals(TipoVehiculo.MOTO, vehiculo.getTipoVehiculo());
        assertEquals("Maria", vehiculo.getNombreConductor());
        assertEquals("2001", vehiculo.getIdentificacionConductor());
        assertEquals(entrada, vehiculo.getHoraEntrada());
        assertEquals(3, vehiculo.getHorasPermanencia());
        assertEquals(4500, vehiculo.getValorPagado());
    }

    @Test
    void toStringContieneDatosPrincipales() {
        vehiculo.setHoraEntrada(LocalDateTime.of(2026, 5, 18, 21, 4));
        EspacioParqueadero espacio = new EspacioParqueadero(3, TipoVehiculo.MOTO, EstadoEspacio.OCUPADO, "M1");
        vehiculo.setEspacioAsignado(espacio);

        String texto = vehiculo.toString();
        assertTrue(texto.contains("Placa: abc123"));
        assertTrue(texto.contains("Tipo: CARRO"));
        assertTrue(texto.contains("Conductor: Juan"));
        assertTrue(texto.contains("Celda: 3"));
        assertTrue(texto.contains("Estado: DENTRO"));
    }
}

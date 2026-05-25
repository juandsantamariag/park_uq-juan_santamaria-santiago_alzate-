package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniquindio.edu.co.parkuq.exception.CampoVacioException;

import static org.junit.jupiter.api.Assertions.*;

class GestorTarifasTest {

    private GestorTarifas gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorTarifas();
    }

    @Test
    void crearYBuscarTarifa() throws CampoVacioException {
        gestor.crearTarifa(new Tarifa(TipoVehiculo.CARRO, 3000, 0));
        Tarifa tarifa = gestor.buscarTarifa(TipoVehiculo.CARRO);
        assertNotNull(tarifa);
        assertEquals(3000, tarifa.getValorPorHora());
    }

    @Test
    void crearOActualizarTarifa() throws CampoVacioException {
        gestor.crearOActualizarTarifa(TipoVehiculo.MOTO, 1500, 0);
        gestor.crearOActualizarTarifa(TipoVehiculo.MOTO, 1800, 0.05);

        assertEquals(1800, gestor.buscarTarifa(TipoVehiculo.MOTO).getValorPorHora());
        assertEquals(0.05, gestor.buscarTarifa(TipoVehiculo.MOTO).getDescuento(), 0.001);
    }

    @Test
    void crearValorInvalidoLanzaExcepcion() {
        assertThrows(CampoVacioException.class, () ->
                gestor.crearTarifa(new Tarifa(TipoVehiculo.CARRO, 0, 0)));
    }
}

package uniquindio.edu.co.parkuq.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TarifaTest {

    @Test
    void calcularTarifaSinDescuento() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 3000, 0);
        assertEquals(6000, tarifa.calcularTarifa(2, 0), 0.01);
    }

    @Test
    void calcularTarifaConDescuentoAdicional() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.MOTO, 2000, 0.10);
        double total = tarifa.calcularTarifa(2, 0.20);
        assertEquals(2800, total, 0.01);
    }

    @Test
    void calcularTarifaDescuentoNoSuperaCienPorCiento() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.BICICLETA, 1000, 0.80);
        double total = tarifa.calcularTarifa(1, 0.50);
        assertEquals(0, total, 0.01);
    }

    @Test
    void gettersSettersYToString() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 2500, 0.05);
        tarifa.setValorPorHora(3000);
        tarifa.setDescuento(0.10);

        assertEquals(TipoVehiculo.CARRO, tarifa.getTipoVehiculo());
        assertEquals(3000, tarifa.getValorPorHora());
        assertEquals(0.10, tarifa.getDescuento(), 0.001);
        assertTrue(tarifa.toString().contains("CARRO"));
    }
}

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductosBancariosTest {
    @Test
    void elCdtVenceEnLaFechaAcordada() {
        LocalDate vencimiento = LocalDate.of(2027, 1, 15);
        CDT cdt = new CDT("CDT-7", "Ana", 1_000_000, vencimiento);

        assertEquals(vencimiento, cdt.getVencimiento());
        assertFalse(cdt.estaVencido(vencimiento.minusDays(1)));
        assertTrue(cdt.estaVencido(vencimiento));
        assertTrue(cdt.estaVencido(vencimiento.plusDays(1)));
    }

    @Test
    void elCreditoCalculaInteresesSobreElSaldoDespuesDeUnAbono() {
        CreditoVivienda credito = new CreditoVivienda(100_000);

        assertEquals(1_100, credito.calcularIntereses(), 0.001);
        credito.pagarCuota(20_000);

        assertEquals(880, credito.calcularIntereses(), 0.001);
        assertEquals("Crédito vivienda - pendiente: $80000.0", credito.generarExtracto());
    }

    @Test
    void unAvanceRechazadoPorCupoNoCambiaLaDeuda() {
        TarjetaCredito tarjeta = new TarjetaCredito(100_000);
        tarjeta.avanzar(60_000);

        assertThrows(IllegalStateException.class, () -> tarjeta.avanzar(40_001));
        assertEquals(1_680, tarjeta.calcularIntereses(), 0.001);

        tarjeta.pagarCuota(10_000);
        assertEquals(1_400, tarjeta.calcularIntereses(), 0.001);
        assertEquals("Tarjeta - deuda: $50000.0", tarjeta.generarExtracto());
    }
}

package poofitness.modelo.pagos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class PagoTest {

    @Test
    void crearPagoCorrectamente() {
        Pago pago = new Pago(150.00, "Mensualidad");

        assertTrue(pago.getIdPago() > 0);
        assertEquals(150.00, pago.getMonto());
        assertEquals("Mensualidad", pago.getConcepto());
        assertNotNull(pago.getFechaPago());
    }

    @Test
    void rechazarMontoCero() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pago(0, "Mensualidad"));
    }

    @Test
    void rechazarMontoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pago(-100, "Mensualidad"));
    }

    @Test
    void rechazarMontoNaN() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pago(Double.NaN, "Mensualidad"));
    }

    @Test
    void rechazarMontoInfinito() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pago(Double.POSITIVE_INFINITY, "Mensualidad"));
    }

    @Test
    void rechazarConceptoNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pago(100, null));
    }

    @Test
    void rechazarConceptoVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pago(100, ""));
    }

    @Test
    void rechazarConceptoConEspacios() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pago(100, "   "));
    }

    @Test
    void asignarIdentificadoresDiferentes() {
        Pago primero = new Pago(100, "Visita");
        Pago segundo = new Pago(200, "Membresía");

        assertNotEquals(primero.getIdPago(), segundo.getIdPago());
    }

    @Test
    void generarFechaDePagoAlCrear() {
        Pago pago = new Pago(100, "Visita");

        assertNotNull(pago.getFechaPago());
    }

    @Test
    void mostrarInformacionEnToString() {
        Pago pago = new Pago(250, "Mensualidad");

        String resultado = pago.toString();

        assertTrue(resultado.contains("Mensualidad"));
        assertTrue(resultado.contains("250.00"));
        assertTrue(resultado.contains("Pago #"));
    }
}
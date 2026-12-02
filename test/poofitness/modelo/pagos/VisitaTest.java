package poofitness.modelo.pagos;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class VisitaTest {

    private final LocalDate hoy = LocalDate.now();

    @Test
    void crearVisitaCorrectamente() {
        Visita visita = new Visita(hoy, 100);

        assertEquals(hoy, visita.getFecha());
        assertFalse(visita.estaPagada());
        assertTrue(visita.esDelDia(hoy));
    }

    @Test
    void rechazarFechaNula() {
        assertThrows(IllegalArgumentException.class,
                () -> new Visita(null, 100));
    }

    @Test
    void rechazarCostoCero() {
        assertThrows(IllegalArgumentException.class,
                () -> new Visita(hoy, 0));
    }

    @Test
    void rechazarCostoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Visita(hoy, -50));
    }

    @Test
    void rechazarCostoNaN() {
        assertThrows(IllegalArgumentException.class,
                () -> new Visita(hoy, Double.NaN));
    }

    @Test
    void rechazarCostoInfinito() {
        assertThrows(IllegalArgumentException.class,
                () -> new Visita(hoy, Double.POSITIVE_INFINITY));
    }

    @Test
    void registrarPagoCorrectamente() {
        Visita visita = new Visita(hoy, 100);
        Pago pago = new Pago(100, "Visita diaria");

        visita.registrarPago(pago);

        assertTrue(visita.estaPagada());
    }

    @Test
    void permitirPagoMayorAlCosto() {
        Visita visita = new Visita(hoy, 100);
        Pago pago = new Pago(150, "Visita diaria");

        visita.registrarPago(pago);

        assertTrue(visita.estaPagada());
    }

    @Test
    void rechazarPagoNulo() {
        Visita visita = new Visita(hoy, 100);

        assertThrows(IllegalArgumentException.class,
                () -> visita.registrarPago(null));
    }

    @Test
    void rechazarPagoInsuficiente() {
        Visita visita = new Visita(hoy, 100);
        Pago pago = new Pago(50, "Visita diaria");

        assertThrows(IllegalArgumentException.class,
                () -> visita.registrarPago(pago));

        assertFalse(visita.estaPagada());
    }

    @Test
    void rechazarSegundoPago() {
        Visita visita = new Visita(hoy, 100);

        visita.registrarPago(new Pago(100, "Primer pago"));

        assertThrows(IllegalStateException.class,
                () -> visita.registrarPago(
                        new Pago(100, "Segundo pago")
                ));
    }

    @Test
    void reconocerMismaFecha() {
        Visita visita = new Visita(hoy, 100);

        assertTrue(visita.esDelDia(hoy));
    }

    @Test
    void rechazarFechaDiferente() {
        Visita visita = new Visita(hoy, 100);

        assertFalse(visita.esDelDia(hoy.plusDays(1)));
    }

    @Test
    void rechazarFechaNulaAlConsultar() {
        Visita visita = new Visita(hoy, 100);

        assertThrows(IllegalArgumentException.class,
                () -> visita.esDelDia(null));
    }

    @Test
    void mostrarInformacionDeVisitaNoPagada() {
        Visita visita = new Visita(hoy, 100);

        assertTrue(visita.toString().contains("pagada=no"));
        assertTrue(visita.toString().contains("100.00"));
    }

    @Test
    void mostrarInformacionDeVisitaPagada() {
        Visita visita = new Visita(hoy, 100);
        visita.registrarPago(new Pago(100, "Visita diaria"));

        assertTrue(visita.toString().contains("pagada=si"));
    }
}
package poofitness.modelo.membresias;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class MembresiaTest {

    private final LocalDate fecha = LocalDate.of(2026, 12, 2);

    // CREACIÓN Y DATOS DE LAS MEMBRESÍAS

    @Test
    void crearMembresiaSemanal() {
        MembresiaSemanal membresia = new MembresiaSemanal(fecha);

        assertAll(
            () -> assertEquals(fecha, membresia.getFechaInicio()),
            () -> assertEquals(fecha.plusWeeks(1), membresia.getFechaVencimiento()),
            () -> assertEquals(150.0, membresia.calcularPrecio()),
            () -> assertEquals("Semanal", membresia.getTipo())
        );
    }

    @Test
    void crearMembresiaMensual() {
        MembresiaMensual membresia = new MembresiaMensual(fecha);

        assertAll(
            () -> assertEquals(fecha, membresia.getFechaInicio()),
            () -> assertEquals(fecha.plusMonths(1), membresia.getFechaVencimiento()),
            () -> assertEquals(450.0, membresia.calcularPrecio()),
            () -> assertEquals("Mensual", membresia.getTipo())
        );
    }

    @Test
    void crearMembresiaAnual() {
        MembresiaAnual membresia = new MembresiaAnual(fecha);

        assertAll(
            () -> assertEquals(fecha, membresia.getFechaInicio()),
            () -> assertEquals(fecha.plusYears(1), membresia.getFechaVencimiento()),
            () -> assertEquals(4500.0, membresia.calcularPrecio()),
            () -> assertEquals("Anual", membresia.getTipo())
        );
    }

    @Test
    void rechazarFechaInicioNula() {
        assertThrows(IllegalArgumentException.class,
                () -> new MembresiaMensual(null));
    }

    // VIGENCIA

    @Test
    void membresiaVigenteEnFechaInicio() {
        MembresiaSemanal membresia = new MembresiaSemanal(fecha);

        assertTrue(membresia.estaVigente(fecha));
    }

    @Test
    void membresiaVigenteEnFechaVencimiento() {
        MembresiaSemanal membresia = new MembresiaSemanal(fecha);

        assertTrue(membresia.estaVigente(fecha.plusWeeks(1)));
    }

    @Test
    void membresiaNoVigenteAntesDeSuInicio() {
        MembresiaMensual membresia = new MembresiaMensual(fecha);

        assertFalse(membresia.estaVigente(fecha.minusDays(1)));
    }

    @Test
    void membresiaNoVigenteDespuesDeSuVencimiento() {
        MembresiaMensual membresia = new MembresiaMensual(fecha);

        assertFalse(membresia.estaVigente(fecha.plusMonths(1).plusDays(1)));
    }

    @Test
    void rechazarFechaDeConsultaNula() {
        MembresiaAnual membresia = new MembresiaAnual(fecha);

        assertThrows(IllegalArgumentException.class,
                () -> membresia.estaVigente(null));
    }

    // PAGOS

    @Test
    void nuevaMembresiaIniciaSinPagar() {
        MembresiaMensual membresia = new MembresiaMensual(fecha);

        assertFalse(membresia.isPagada());
    }

    @Test
    void registrarPagoCambiaEstado() {
        MembresiaMensual membresia = new MembresiaMensual(fecha);

        membresia.registrarPago();

        assertTrue(membresia.isPagada());
    }

    // PRECIOS

    @Test
    void calcularPrecioSinPromocion() {
        MembresiaMensual membresia = new MembresiaMensual(fecha);

        assertEquals(450.0, membresia.calcularPrecioFinal(null));
    }

    // RENOVACIONES

    @Test
    void renovarMembresiaVigenteExtiendeVencimiento() {
        LocalDate inicio = LocalDate.now().plusDays(2);
        MembresiaSemanal membresia = new MembresiaSemanal(inicio);

        membresia.registrarPago();

        LocalDate vencimientoAnterior = membresia.getFechaVencimiento();

        membresia.renovar();

        assertEquals(
            vencimientoAnterior.plusDays(1).plusWeeks(1),
            membresia.getFechaVencimiento()
        );
        assertFalse(membresia.isPagada());
    }

    @Test
    void renovarMembresiaVencidaComienzaHoy() {
        LocalDate inicio = LocalDate.now().minusMonths(2);
        MembresiaMensual membresia = new MembresiaMensual(inicio);

        membresia.registrarPago();
        membresia.renovar();

        assertEquals(LocalDate.now(), membresia.getFechaInicio());
        assertEquals(LocalDate.now().plusMonths(1),
                membresia.getFechaVencimiento());
        assertFalse(membresia.isPagada());
    }

    @Test
    void renovarMembresiaQueVenceHoyComienzaHoy() {
        LocalDate inicio = LocalDate.now().minusWeeks(1);
        MembresiaSemanal membresia = new MembresiaSemanal(inicio);

        membresia.renovar();

        assertEquals(LocalDate.now(), membresia.getFechaInicio());
        assertEquals(LocalDate.now().plusWeeks(1),
                membresia.getFechaVencimiento());
    }
}
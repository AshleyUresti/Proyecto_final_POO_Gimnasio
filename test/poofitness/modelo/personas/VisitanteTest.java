package poofitness.modelo.personas;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import poofitness.modelo.pagos.Pago;
import poofitness.modelo.pagos.Visita;

class VisitanteTest {

    private final LocalDate hoy = LocalDate.now();

    @Test
    void crearVisitanteCorrectamente() {
        Visitante visitante = new Visitante(
                1, "Ana", "9211234567", hoy
        );

        assertEquals(1, visitante.getIdCliente());
        assertEquals("Ana", visitante.getNombre());
        assertEquals("Visitante", visitante.obtenerRol());
        assertTrue(visitante.getVisitas().isEmpty());
    }

    @Test
    void registrarVisitaCorrectamente() {
        Visitante visitante = crearVisitante();
        Visita visita = new Visita(hoy, 100);

        visitante.registrarVisita(visita);

        assertEquals(1, visitante.getVisitas().size());
        assertSame(visita, visitante.getVisitas().get(0));
    }

    @Test
    void rechazarVisitaNula() {
        Visitante visitante = crearVisitante();

        assertThrows(IllegalArgumentException.class,
                () -> visitante.registrarVisita(null));
    }

    @Test
    void reconocerVisitaPagadaDelDia() {
        Visitante visitante = crearVisitante();
        Visita visita = new Visita(hoy, 100);
        visita.registrarPago(new Pago(100, "Visita diaria"));

        visitante.registrarVisita(visita);

        assertTrue(visitante.tieneVisitaPagada(hoy));
    }

    @Test
    void noReconocerVisitaSinPagar() {
        Visitante visitante = crearVisitante();
        visitante.registrarVisita(new Visita(hoy, 100));

        assertFalse(visitante.tieneVisitaPagada(hoy));
    }

    @Test
    void noReconocerVisitaDeOtroDia() {
        Visitante visitante = crearVisitante();
        Visita visita = new Visita(hoy.minusDays(1), 100);
        visita.registrarPago(new Pago(100, "Visita anterior"));

        visitante.registrarVisita(visita);

        assertFalse(visitante.tieneVisitaPagada(hoy));
    }

    @Test
    void rechazarFechaNulaAlConsultarVisitas() {
        Visitante visitante = crearVisitante();

        assertThrows(IllegalArgumentException.class,
                () -> visitante.tieneVisitaPagada(null));
    }

    @Test
    void permitirAccesoConVisitaPagadaDelDia() {
        Visitante visitante = crearVisitante();
        Visita visita = new Visita(hoy, 100);
        visita.registrarPago(new Pago(100, "Visita diaria"));
        visitante.registrarVisita(visita);

        var resultado = visitante.verificarAcceso(hoy.atTime(10, 0));

        assertTrue(resultado.isConcedido());
    }

    @Test
    void denegarAccesoSinVisitaPagada() {
        Visitante visitante = crearVisitante();
        visitante.registrarVisita(new Visita(hoy, 100));

        var resultado = visitante.verificarAcceso(hoy.atTime(10, 0));

        assertFalse(resultado.isConcedido());
    }

    @Test
    void rechazarFechaHoraNulaAlVerificarAcceso() {
        Visitante visitante = crearVisitante();

        assertThrows(IllegalArgumentException.class,
                () -> visitante.verificarAcceso(null));
    }

    @Test
    void devolverCopiaNoModificableDeVisitas() {
        Visitante visitante = crearVisitante();
        visitante.registrarVisita(new Visita(hoy, 100));

        assertThrows(UnsupportedOperationException.class,
                () -> visitante.getVisitas().clear());
    }

    @Test
    void mostrarCantidadDeVisitasEnToString() {
        Visitante visitante = crearVisitante();
        visitante.registrarVisita(new Visita(hoy, 100));

        assertTrue(visitante.toString().contains("visitas=1"));
    }

    private Visitante crearVisitante() {
        return new Visitante(1, "Ana", "9211234567", hoy);
    }
}
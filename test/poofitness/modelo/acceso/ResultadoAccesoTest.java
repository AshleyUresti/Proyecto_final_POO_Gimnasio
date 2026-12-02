package poofitness.modelo.acceso;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class ResultadoAccesoTest {

    @Test
    void debeCrearResultadoConAccesoConcedido() {
        ResultadoAcceso resultado = new ResultadoAcceso(
                "Ana", "Socio", true, "Membresía vigente"
        );

        assertTrue(resultado.isConcedido());
        assertEquals("Membresía vigente", resultado.getMotivo());
    }

    @Test
    void debeCrearResultadoConAccesoDenegado() {
        ResultadoAcceso resultado = new ResultadoAcceso(
                "Carlos", "Visitante", false, "Visita no pagada"
        );

        assertFalse(resultado.isConcedido());
        assertEquals("Visita no pagada", resultado.getMotivo());
    }

    @Test
    void debeRechazarNombreNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ResultadoAcceso(null, "Socio", true, "Membresía vigente")
        );
    }

    @Test
    void debeRechazarNombreVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ResultadoAcceso(" ", "Socio", true, "Membresía vigente")
        );
    }

    @Test
    void debeRechazarTipoClienteNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ResultadoAcceso("Ana", null, true, "Membresía vigente")
        );
    }

    @Test
    void debeRechazarTipoClienteVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ResultadoAcceso("Ana", " ", true, "Membresía vigente")
        );
    }

    @Test
    void debeRechazarMotivoNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ResultadoAcceso("Ana", "Socio", true, null)
        );
    }

    @Test
    void debeRechazarMotivoVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ResultadoAcceso("Ana", "Socio", true, " ")
        );
    }

    @Test
    void toStringDebeMostrarAccesoConcedido() {
        ResultadoAcceso resultado = new ResultadoAcceso(
                "Ana", "Socio", true, "Membresía vigente"
        );

        assertEquals(
                "Ana (Socio) -> ACCESO CONCEDIDO | Membresía vigente",
                resultado.toString()
        );
    }

    @Test
    void toStringDebeMostrarAccesoDenegado() {
        ResultadoAcceso resultado = new ResultadoAcceso(
                "Carlos", "Visitante", false, "Visita no pagada"
        );

        assertEquals(
                "Carlos (Visitante) -> ACCESO DENEGADO | Visita no pagada",
                resultado.toString()
        );
    }
}
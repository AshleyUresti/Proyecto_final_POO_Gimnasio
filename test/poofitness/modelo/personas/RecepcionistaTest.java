package poofitness.modelo.personas;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import poofitness.modelo.membresias.MembresiaMensual;
import poofitness.modelo.promociones.DescuentoEstudiante;

class RecepcionistaTest {

    private Recepcionista recepcionista;

    @BeforeEach
    void setUp() {
        recepcionista = new Recepcionista(
                1, "Laura", "9211234567",
                LocalDate.now(), "Matutino"
        );
    }

    @Test
    void debeCrearRecepcionistaConDatosValidos() {
        assertEquals(1, recepcionista.getIdEmpleado());
        assertEquals("Matutino", recepcionista.getTurno());
        assertTrue(recepcionista.isActivo());
    }

    @Test
    void debeRechazarTurnoNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Recepcionista(
                        2, "Laura", "9211234567", LocalDate.now(), null
                )
        );
    }

    @Test
    void debeRechazarTurnoVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Recepcionista(
                        2, "Laura", "9211234567", LocalDate.now(), " "
                )
        );
    }

    @Test
    void debeActualizarTurno() {
        recepcionista.setTurno("Vespertino");

        assertEquals("Vespertino", recepcionista.getTurno());
    }

    @Test
    void debeEliminarEspaciosDelTurno() {
        recepcionista.setTurno("  Nocturno  ");

        assertEquals("Nocturno", recepcionista.getTurno());
    }

    @Test
    void debeRechazarTurnoNuloAlActualizar() {
        assertThrows(
                IllegalArgumentException.class,
                () -> recepcionista.setTurno(null)
        );
    }

    @Test
    void debeRechazarTurnoVacioAlActualizar() {
        assertThrows(
                IllegalArgumentException.class,
                () -> recepcionista.setTurno("")
        );
    }

    @Test
    void debeInformarHorarioDelGimnasio() {
        String horario = recepcionista.informarHorario();

        assertTrue(horario.contains("07:00 a 22:00"));
        assertTrue(horario.contains("08:00 a 15:00"));
    }

    @Test
    void debeAplicarPrecioDeMembresiaSinPromocion() {
        MembresiaMensual membresia =
                new MembresiaMensual(LocalDate.now());

        double precio = recepcionista.aplicarDescuento(membresia, null);

        assertEquals(450.0, precio, 0.001);
    }

    @Test
    void debeAplicarPromocionRecibida() {
        MembresiaMensual membresia =
                new MembresiaMensual(LocalDate.now());

        double precio = recepcionista.aplicarDescuento(
                membresia, new DescuentoEstudiante()
        );

        assertEquals(337.5, precio, 0.001);
    }

    @Test
    void debeRechazarMembresiaNula() {
        assertThrows(
                IllegalArgumentException.class,
                () -> recepcionista.aplicarDescuento(
                        null, new DescuentoEstudiante()
                )
        );
    }

    @Test
    void debeMostrarTurnoEnToString() {
        assertTrue(recepcionista.toString().contains("[turno=Matutino]"));
    }

    @Test
    void debeMostrarRolCorrecto() {
        assertEquals("Recepcionista", recepcionista.obtenerRol());
    }
}
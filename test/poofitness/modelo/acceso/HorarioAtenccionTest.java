package poofitness.modelo.acceso;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class HorarioAtencionTest {

    private HorarioAtencion horario;

    @BeforeEach
    void setUp() {
        horario = new HorarioAtencion();
    }

    // ENTRE SEMANA

    @Test
    void debeEstarAbiertoAlInicioDelHorarioEntreSemana() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 7, 7, 0);

        assertTrue(horario.estaAbierto(fecha, false));
    }

    @Test
    void debeEstarAbiertoDuranteElHorarioEntreSemana() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 7, 14, 30);

        assertTrue(horario.estaAbierto(fecha, false));
    }

    @Test
    void debeEstarCerradoAntesDeAbrirEntreSemana() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 7, 6, 59);

        assertFalse(horario.estaAbierto(fecha, false));
    }

    @Test
    void debeEstarCerradoALaHoraExactaDelCierreEntreSemana() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 7, 22, 0);

        assertFalse(horario.estaAbierto(fecha, false));
    }

    // FINES DE SEMANA

    @Test
    void debeEstarAbiertoElSabadoDesdeLasOcho() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 5, 8, 0);

        assertTrue(horario.estaAbierto(fecha, false));
    }

    @Test
    void debeEstarAbiertoElDomingoDuranteElHorario() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 6, 12, 0);

        assertTrue(horario.estaAbierto(fecha, false));
    }

    @Test
    void debeEstarCerradoAntesDeAbrirEnFinDeSemana() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 5, 7, 59);

        assertFalse(horario.estaAbierto(fecha, false));
    }

    @Test
    void debeEstarCerradoALaHoraExactaDelCierreEnFinDeSemana() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 6, 15, 0);

        assertFalse(horario.estaAbierto(fecha, false));
    }

    // DÍAS FESTIVOS

    @Test
    void debeUsarHorarioReducidoEnDiaFestivo() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 7, 10, 0);

        assertTrue(horario.estaAbierto(fecha, true));
    }

    @Test
    void debeEstarCerradoEnDiaFestivoAntesDeLasOcho() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 7, 7, 30);

        assertFalse(horario.estaAbierto(fecha, true));
    }

    @Test
    void debeEstarCerradoEnDiaFestivoALasQuince() {
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 7, 15, 0);

        assertFalse(horario.estaAbierto(fecha, true));
    }

    // VALIDACIONES Y CONSULTAS

    @Test
    void debeRechazarUnaFechaNula() {
        assertThrows(
                IllegalArgumentException.class,
                () -> horario.estaAbierto(null, false)
        );
    }

    @Test
    void debeConsultarElHorarioCorrectamente() {
        String esperado =
                "Entre semana: 07:00 a 22:00 hrs.\n" +
                "Fines de semana y festivos: 08:00 a 15:00 hrs.";

        assertEquals(esperado, horario.consultarHorario());
    }

    @Test
    void toStringDebeDevolverElHorarioDeAtencion() {
        assertEquals(horario.consultarHorario(), horario.toString());
    }
}
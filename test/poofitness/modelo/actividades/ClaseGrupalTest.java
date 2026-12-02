package poofitness.modelo.actividades;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import poofitness.modelo.personas.Entrenador;
import poofitness.modelo.personas.Socio;

class ClaseGrupalTest {

    private final LocalDateTime inicio =
            LocalDateTime.of(2026, 12, 5, 10, 0);

    private final LocalDateTime fin =
            LocalDateTime.of(2026, 12, 5, 11, 0);

    private ClaseGrupal crearClase() {
        return new ClaseGrupal(TipoClase.YOGA, inicio, fin);
    }

    private Entrenador crearEntrenador() {
        return new Entrenador(
                1, "Carlos", "9211234567",
                LocalDate.now(), "Yoga"
        );
    }

    private Socio crearSocio(int id) {
        return new Socio(
                id, "Socio " + id, "9211234567",
                LocalDate.now(), false
        );
    }

    @Test
    void crearClaseCorrectamente() {
        ClaseGrupal clase = crearClase();

        assertTrue(clase.getIdClase() > 0);
        assertEquals(EstadoClase.PROGRAMADA, clase.getEstado());
        assertNull(clase.getEntrenador());
        assertTrue(clase.getInscritos().isEmpty());
    }

    @Test
    void rechazarTipoNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new ClaseGrupal(null, inicio, fin));
    }

    @Test
    void rechazarHoraInicioNula() {
        assertThrows(IllegalArgumentException.class,
                () -> new ClaseGrupal(
                        TipoClase.YOGA, null, fin
                ));
    }

    @Test
    void rechazarHoraFinNula() {
        assertThrows(IllegalArgumentException.class,
                () -> new ClaseGrupal(
                        TipoClase.YOGA, inicio, null
                ));
    }

    @Test
    void rechazarHoraFinalAnteriorAlInicio() {
        assertThrows(IllegalArgumentException.class,
                () -> new ClaseGrupal(
                        TipoClase.YOGA,
                        inicio,
                        inicio.minusHours(1)
                ));
    }

    @Test
    void rechazarHoraFinalIgualAlInicio() {
        assertThrows(IllegalArgumentException.class,
                () -> new ClaseGrupal(
                        TipoClase.YOGA, inicio, inicio
                ));
    }

    @Test
    void asignarEntrenadorCorrectamente() {
        ClaseGrupal clase = crearClase();
        Entrenador entrenador = crearEntrenador();

        clase.asignarEntrenador(entrenador);

        assertSame(entrenador, clase.getEntrenador());
    }

    @Test
    void rechazarEntrenadorNulo() {
        ClaseGrupal clase = crearClase();

        assertThrows(IllegalArgumentException.class,
                () -> clase.asignarEntrenador(null));
    }

    @Test
    void inscribirSocioCorrectamente() {
        ClaseGrupal clase = crearClase();
        Socio socio = crearSocio(1);

        clase.inscribirSocio(socio);

        assertEquals(1, clase.getInscritos().size());
        assertSame(socio, clase.getInscritos().get(0));
    }

    @Test
    void rechazarSocioNulo() {
        ClaseGrupal clase = crearClase();

        assertThrows(IllegalArgumentException.class,
                () -> clase.inscribirSocio(null));
    }

    @Test
    void rechazarSocioDuplicado() {
        ClaseGrupal clase = crearClase();
        Socio socio = crearSocio(1);

        clase.inscribirSocio(socio);

        assertThrows(IllegalArgumentException.class,
                () -> clase.inscribirSocio(socio));

        assertEquals(1, clase.getInscritos().size());
    }

    @Test
    void inscribirVariosSocios() {
        ClaseGrupal clase = crearClase();

        clase.inscribirSocio(crearSocio(1));
        clase.inscribirSocio(crearSocio(2));
        clase.inscribirSocio(crearSocio(3));

        assertEquals(3, clase.getInscritos().size());
    }

    @Test
    void modificarHorarioCorrectamente() {
        ClaseGrupal clase = crearClase();

        LocalDateTime nuevoInicio = inicio.plusDays(1);
        LocalDateTime nuevoFin = fin.plusDays(1);

        clase.modificarHorario(nuevoInicio, nuevoFin);

        assertTrue(clase.toString().contains("06/12/2026"));
    }

    @Test
    void rechazarInicioNuloAlModificarHorario() {
        ClaseGrupal clase = crearClase();

        assertThrows(IllegalArgumentException.class,
                () -> clase.modificarHorario(null, fin));
    }

    @Test
    void rechazarFinNuloAlModificarHorario() {
        ClaseGrupal clase = crearClase();

        assertThrows(IllegalArgumentException.class,
                () -> clase.modificarHorario(inicio, null));
    }

    @Test
    void rechazarHorarioInvalidoAlModificar() {
        ClaseGrupal clase = crearClase();

        assertThrows(IllegalArgumentException.class,
                () -> clase.modificarHorario(fin, inicio));
    }

    @Test
    void cancelarClaseCorrectamente() {
        ClaseGrupal clase = crearClase();

        clase.cancelar();

        assertEquals(EstadoClase.CANCELADA, clase.getEstado());
    }

    @Test
    void rechazarSegundaCancelacion() {
        ClaseGrupal clase = crearClase();
        clase.cancelar();

        assertThrows(IllegalStateException.class,
                clase::cancelar);
    }

    @Test
    void impedirAsignarEntrenadorEnClaseCancelada() {
        ClaseGrupal clase = crearClase();
        clase.cancelar();

        assertThrows(IllegalStateException.class,
                () -> clase.asignarEntrenador(crearEntrenador()));
    }

    @Test
    void impedirInscribirSocioEnClaseCancelada() {
        ClaseGrupal clase = crearClase();
        clase.cancelar();

        assertThrows(IllegalStateException.class,
                () -> clase.inscribirSocio(crearSocio(1)));
    }

    @Test
    void impedirModificarHorarioEnClaseCancelada() {
        ClaseGrupal clase = crearClase();
        clase.cancelar();

        assertThrows(IllegalStateException.class,
                () -> clase.modificarHorario(
                        inicio.plusDays(1),
                        fin.plusDays(1)
                ));
    }

    @Test
    void devolverListaNoModificableDeInscritos() {
        ClaseGrupal clase = crearClase();
        clase.inscribirSocio(crearSocio(1));

        assertThrows(UnsupportedOperationException.class,
                () -> clase.getInscritos().clear());
    }

    @Test
    void mostrarDatosDeClaseEnToString() {
        ClaseGrupal clase = crearClase();

        String resultado = clase.toString();

        assertTrue(resultado.contains("Clase grupal #"));
        assertTrue(resultado.contains("YOGA"));
        assertTrue(resultado.contains("PROGRAMADA"));
        assertTrue(resultado.contains("Por asignar"));
        assertTrue(resultado.contains("Socios: 0"));
    }

    @Test
    void mostrarNombreDelEntrenadorEnToString() {
        ClaseGrupal clase = crearClase();
        clase.asignarEntrenador(crearEntrenador());

        assertTrue(clase.toString().contains("Carlos"));
    }

    @Test
    void asignarIdentificadoresDiferentes() {
        ClaseGrupal primera = crearClase();
        ClaseGrupal segunda = crearClase();

        assertNotEquals(primera.getIdClase(), segunda.getIdClase());
    }
}
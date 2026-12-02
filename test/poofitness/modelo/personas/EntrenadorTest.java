package poofitness.modelo.personas;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class EntrenadorTest {

    private final LocalDate hoy = LocalDate.now();

    @Test
    void crearEntrenadorCorrectamente() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");

        assertEquals(1, entrenador.getIdEmpleado());
        assertEquals("Carlos", entrenador.getNombre());
        assertEquals("Fuerza", entrenador.getEspecialidad());
        assertEquals("Entrenador", entrenador.obtenerRol());
        assertTrue(entrenador.getSocios().isEmpty());
        assertTrue(entrenador.isActivo());
    }

    @Test
    void rechazarEspecialidadNulaAlCrear() {
        assertThrows(IllegalArgumentException.class,
                () -> new Entrenador(1, "Carlos", "9211234567", hoy, null));
    }

    @Test
    void rechazarEspecialidadVaciaAlCrear() {
        assertThrows(IllegalArgumentException.class,
                () -> new Entrenador(1, "Carlos", "9211234567", hoy, " "));
    }

    @Test
    void actualizarEspecialidad() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");

        entrenador.setEspecialidad("Cardio");

        assertEquals("Cardio", entrenador.getEspecialidad());
    }

    @Test
    void eliminarEspaciosDeEspecialidad() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", " Fuerza ");

        assertEquals("Fuerza", entrenador.getEspecialidad());
    }

    @Test
    void rechazarEspecialidadNulaAlActualizar() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");

        assertThrows(IllegalArgumentException.class,
                () -> entrenador.setEspecialidad(null));
    }

    @Test
    void rechazarEspecialidadVaciaAlActualizar() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");

        assertThrows(IllegalArgumentException.class,
                () -> entrenador.setEspecialidad(" "));
    }

    @Test
    void agregarSocioCorrectamente() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");
        Socio socio = crearSocio(1);

        entrenador.agregarSocio(socio);

        assertEquals(1, entrenador.getSocios().size());
        assertSame(entrenador, socio.getEntrenador());
    }

    @Test
    void rechazarSocioNulo() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");

        assertThrows(IllegalArgumentException.class,
                () -> entrenador.agregarSocio(null));
    }

    @Test
    void noAgregarSocioDuplicado() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");
        Socio socio = crearSocio(1);

        entrenador.agregarSocio(socio);
        entrenador.agregarSocio(socio);

        assertEquals(1, entrenador.getSocios().size());
    }

    @Test
    void reasignarSocioAOtroEntrenador() {
        Entrenador primero = crearEntrenador(1, "Carlos", "Fuerza");
        Entrenador segundo = crearEntrenador(2, "Laura", "Cardio");
        Socio socio = crearSocio(1);

        primero.agregarSocio(socio);
        segundo.agregarSocio(socio);

        assertTrue(primero.getSocios().isEmpty());
        assertEquals(1, segundo.getSocios().size());
        assertSame(segundo, socio.getEntrenador());
    }

    @Test
    void quitarSocioCorrectamente() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");
        Socio socio = crearSocio(1);

        entrenador.agregarSocio(socio);
        entrenador.quitarSocio(socio);

        assertTrue(entrenador.getSocios().isEmpty());
        assertNull(socio.getEntrenador());
    }

    @Test
    void rechazarSocioNuloAlQuitar() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");

        assertThrows(IllegalArgumentException.class,
                () -> entrenador.quitarSocio(null));
    }

    @Test
    void devolverListaNoModificableDeSocios() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");
        entrenador.agregarSocio(crearSocio(1));

        assertThrows(UnsupportedOperationException.class,
                () -> entrenador.getSocios().clear());
    }

    @Test
    void mostrarEspecialidadEnToString() {
        Entrenador entrenador = crearEntrenador(1, "Carlos", "Fuerza");

        assertTrue(entrenador.toString().contains("Fuerza"));
    }

    private Entrenador crearEntrenador(int id, String nombre, String especialidad) {
        return new Entrenador(id, nombre, "9211234567", hoy, especialidad);
    }

    private Socio crearSocio(int id) {
        return new Socio(id, "Socio " + id, "9211234567", hoy, false);
    }
}
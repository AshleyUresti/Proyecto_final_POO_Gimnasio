package poofitness.modelo.personas;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class PersonaTest {

    @Test
    void crearPersonaConDatosValidos() {
        Socio socio = new Socio(
                1,
                " Kitty ",
                " 9211234567 ",
                LocalDate.of(2026, 12, 1),
                false
        );

        assertEquals("Kitty", socio.getNombre());
        assertEquals("9211234567", socio.getTelefono());
        assertEquals(LocalDate.of(2026, 12, 1), socio.getFechaRegistro());
    }

    @Test
    void rechazarNombreVacio() {
        assertThrows(IllegalArgumentException.class, () ->
                new Socio(1, " ", "9211234567",
                        LocalDate.now(), false)
        );
    }

    @Test
    void rechazarNombreNulo() {
        assertThrows(IllegalArgumentException.class, () ->
                new Socio(1, null, "9211234567",
                        LocalDate.now(), false)
        );
    }

    @Test
    void rechazarTelefonoVacio() {
        assertThrows(IllegalArgumentException.class, () ->
                new Socio(1, "Kitty", " ",
                        LocalDate.now(), false)
        );
    }

    @Test
    void rechazarFechaRegistroNula() {
        assertThrows(IllegalArgumentException.class, () ->
                new Socio(1, "Kitty", "9211234567",
                        null, false)
        );
    }

    @Test
    void modificarNombreCorrectamente() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), false
        );

        socio.setNombre(" Astra ");

        assertEquals("Astra", socio.getNombre());
    }

    @Test
    void rechazarModificarTelefonoConValorVacio() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), false
        );

        assertThrows(IllegalArgumentException.class, () ->
                socio.setTelefono(" ")
        );
    }

    @Test
    void obtenerRolCorrectamente() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), false
        );

        assertEquals("Socio", socio.obtenerRol());
    }
}
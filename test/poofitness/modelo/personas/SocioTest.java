
package poofitness.modelo.personas;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class SocioTest {

    @Test
    void nuevoSocioNoTieneCredencialVigente() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), true
        );

        assertFalse(socio.tieneCredencialVigente());
    }

    @Test
    void estudiantePuedeActivarCredencial() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), true
        );

        socio.setCredencialVigente(true);

        assertTrue(socio.tieneCredencialVigente());
    }

    @Test
    void estudiantePuedeDesactivarCredencial() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), true
        );

        socio.setCredencialVigente(true);
        socio.setCredencialVigente(false);

        assertFalse(socio.tieneCredencialVigente());
    }

    @Test
    void socioNoEstudianteNoPuedeActivarCredencial() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), false
        );

        assertThrows(IllegalStateException.class, () ->
                socio.setCredencialVigente(true)
        );
    }

    @Test
    void socioSinMembresiaNoTieneMembresiaVigente() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), false
        );

        assertFalse(socio.tieneMembresiaVigente());
    }

    @Test
    void rechazarAsignarPlanNulo() {
        Socio socio = new Socio(
                1, "Kitty", "9211234567",
                LocalDate.now(), false
        );

        assertThrows(IllegalArgumentException.class, () ->
                socio.setPlan(null)
        );
    }
}
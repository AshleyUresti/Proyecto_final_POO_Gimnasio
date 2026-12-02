package poofitness.modelo.promociones;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import poofitness.modelo.personas.Socio;

class DescuentoEstudianteTest {

    private final DescuentoEstudiante descuento = new DescuentoEstudiante();

    private Socio crearSocio(boolean estudiante) {
        return new Socio(
                1,
                "Kitty",
                "9211234567",
                LocalDate.of(2026, 12, 2),
                estudiante
        );
    }

    @Test
    void nombreDePromocionCorrecto() {
        assertEquals("Descuento de estudiante", descuento.getNombre());
    }

    @Test
    void porcentajeDeDescuentoEsVeinticinco() {
        assertEquals(25.0, descuento.getPorcentaje());
    }

    @Test
    void estudianteConCredencialVigentePuedeAplicar() {
        Socio socio = crearSocio(true);
        socio.setCredencialVigente(true);

        assertTrue(descuento.esAplicable(socio));
    }

    @Test
    void estudianteSinCredencialVigenteNoPuedeAplicar() {
        Socio socio = crearSocio(true);

        assertFalse(descuento.esAplicable(socio));
    }

    @Test
    void socioNoEstudianteNoPuedeAplicar() {
        Socio socio = crearSocio(false);

        assertFalse(descuento.esAplicable(socio));
    }

    @Test
    void promocionNoEsAplicableASocioNulo() {
        assertFalse(descuento.esAplicable(null));
    }

    @Test
    void calcularDescuentoDelVeinticincoPorCiento() {
        assertEquals(112.5, descuento.calcularDescuento(450.0), 0.001);
    }

    @Test
    void calcularPrecioFinalDeMembresiaMensual() {
        assertEquals(337.5,
                descuento.calcularPrecioConDescuento(450.0), 0.001);
    }

    @Test
    void calcularPrecioFinalDeMembresiaSemanal() {
        assertEquals(112.5,
                descuento.calcularPrecioConDescuento(150.0), 0.001);
    }
}
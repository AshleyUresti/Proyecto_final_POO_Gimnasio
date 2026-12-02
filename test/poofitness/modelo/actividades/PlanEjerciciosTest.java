package poofitness.modelo.actividades;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlanEjerciciosTest {

    private PlanEjercicios plan;

    @BeforeEach
    void setUp() {
        plan = new PlanEjercicios("Aumentar masa muscular");
    }

    @Test
    void debeCrearPlanConObjetivo() {
        assertTrue(plan.toString().contains("Aumentar masa muscular"));
    }

    @Test
    void debeIniciarSinEjercicios() {
        assertTrue(plan.getEjercicios().isEmpty());
    }

    @Test
    void debeAgregarEjercicio() {
        plan.agregarEjercicio("Sentadillas");

        assertTrue(plan.getEjercicios().contains("Sentadillas"));
    }

    @Test
    void debeAgregarVariosEjercicios() {
        plan.agregarEjercicio("Sentadillas");
        plan.agregarEjercicio("Flexiones");
        plan.agregarEjercicio("Abdominales");

        assertEquals(3, plan.getEjercicios().size());
    }

    @Test
    void debeActualizarObjetivo() {
        plan.actualizarObjetivo("Mejorar resistencia");

        assertTrue(plan.toString().contains("Mejorar resistencia"));
    }

    @Test
    void debeRechazarObjetivoNuloAlCrear() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PlanEjercicios(null)
        );
    }

    @Test
    void debeRechazarObjetivoVacioAlCrear() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PlanEjercicios(" ")
        );
    }

    @Test
    void debeRechazarEjercicioNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> plan.agregarEjercicio(null)
        );
    }

    @Test
    void debeRechazarEjercicioVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> plan.agregarEjercicio(" ")
        );
    }

    @Test
    void debeRechazarObjetivoNuloAlActualizar() {
        assertThrows(
                IllegalArgumentException.class,
                () -> plan.actualizarObjetivo(null)
        );
    }

    @Test
    void debeRechazarObjetivoVacioAlActualizar() {
        assertThrows(
                IllegalArgumentException.class,
                () -> plan.actualizarObjetivo("")
        );
    }

    @Test
    void noDebePermitirModificarLaListaDeEjerciciosDesdeElExterior() {
        plan.agregarEjercicio("Sentadillas");

        List<String> ejercicios = plan.getEjercicios();

        assertThrows(
                UnsupportedOperationException.class,
                () -> ejercicios.add("Correr")
        );
    }

    @Test
    void toStringDebeMostrarLosEjercicios() {
        plan.agregarEjercicio("Sentadillas");
        plan.agregarEjercicio("Flexiones");

        String resultado = plan.toString();

        assertTrue(resultado.contains("Sentadillas"));
        assertTrue(resultado.contains("Flexiones"));
    }
}
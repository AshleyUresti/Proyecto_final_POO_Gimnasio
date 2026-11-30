package poofitness.modelo.actividades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Plan de ejercicios de un socio, a cargo de su entrenador personalizado (RF-08).
 */
public class PlanEjercicios {

    // ENCAPSULACION:
    private String objetivo;
    private List<String> ejercicios;
    private LocalDate fechaCreacion;
    private LocalDate fechaActualizacion;

    public PlanEjercicios(String objetivo) {
        validarTexto(objetivo, "El objetivo");
        this.objetivo = objetivo;
        this.ejercicios = new ArrayList<>();
        this.fechaCreacion = LocalDate.now();
        this.fechaActualizacion = fechaCreacion;
    }

    public void agregarEjercicio(String ejercicio) {
        validarTexto(ejercicio, "El ejercicio");
        ejercicios.add(ejercicio);
        fechaActualizacion = LocalDate.now();
    }

    public void actualizarObjetivo(String objetivo) {
        validarTexto(objetivo, "El objetivo");
        this.objetivo = objetivo;
        fechaActualizacion = LocalDate.now();
    }

    /**
     * Devuelve los ejercicios en una lista de solo lectura.
     */
    public List<String> getEjercicios() {
        return Collections.unmodifiableList(ejercicios);
    }

    private void validarTexto(String texto, String campo) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(campo + " es obligatorio");
        }
    }

    @Override
    public String toString() {
        return "Plan [objetivo=" + objetivo
                + ", ejercicios=" + ejercicios
                + ", creado=" + fechaCreacion
                + ", actualizado=" + fechaActualizacion + "]";
    }
}

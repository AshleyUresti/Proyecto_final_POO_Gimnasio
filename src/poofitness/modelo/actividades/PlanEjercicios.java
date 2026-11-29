package poofitness.modelo.actividades;

import java.time.LocalDate;
import java.util.List;

public class PlanEjercicios {
    private String objetivo;
    private List<String> ejercicios;
    private LocalDate fechaCreacion;
    private LocalDate fechaActualizacion;

    public PlanEjercicios(String objetivo){
        this.objetivo = objetivo;
    }

    // public void agregarEjercicio(String ejercicio)
    // public void actualizarObjetivo(String objetivo)
    // public List<Sting> getEjercicios()
    // public String toString() --> @Override
}
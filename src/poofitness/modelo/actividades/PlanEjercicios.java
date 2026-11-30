package poofitness.modelo.actividades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PlanEjercicios {
    private String objetivo;
    private List<String> ejercicios;
    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern(
            "dd/MM/YY",
            Locale.forLanguageTag("es-MX")
        );
    private LocalDate fechaCreacion;
    private LocalDate fechaActualizacion;

    public PlanEjercicios(String objetivo){
        if (objetivo == null || objetivo.isBlank()){
            throw new IllegalArgumentException("El objetivo no puede estar vacio");
        }
        this.objetivo = objetivo;
        this.ejercicios = new ArrayList<>();
        this.fechaCreacion = LocalDate.now();
        this.fechaActualizacion = LocalDate.now();
    }

    public void agregarEjercicio(String ejercicio){
        if (ejercicio == null || ejercicio.isBlank()) {
            throw new IllegalArgumentException("El ejercicio no puede estar vacio");
        }

        ejercicios.add(ejercicio);
        fechaActualizacion = LocalDate.now();
    }
    
    public void actualizarObjetivo(String objetivo){
        if (objetivo == null || objetivo.isBlank()) {
            throw new IllegalArgumentException("El objetivo no puede estar vacio");
        }

        this.objetivo = objetivo;
        fechaActualizacion = LocalDate.now();
    }
    
    public List<String> getEjercicios(){
        ArrayList<String> listaEjercicios = new ArrayList<>();
        for (String x : ejercicios) {
            listaEjercicios.add(x);
        }
        return listaEjercicios;
    }

    @Override
    public String toString(){
        return "Plan de ejercicios" +
            "\nObjetivo:" + objetivo +
            "\nEjercicios: " + getEjercicios() +
            "\nFecha de creacion: " + fechaCreacion.format(FORMATO_FECHA) +
            "\nÚltima actualización: " + fechaActualizacion.format(FORMATO_FECHA);
    }
}
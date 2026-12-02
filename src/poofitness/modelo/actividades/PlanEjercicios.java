package poofitness.modelo.actividades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class PlanEjercicios {
    private String objetivo;
    private List<String> ejercicios;
    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern(
            "dd/MM/yyyy",
            Locale.forLanguageTag("es-MX")
        );
    private LocalDate fechaCreacion;
    private LocalDate fechaActualizacion;

    public PlanEjercicios(String objetivo){
        validarTexto(objetivo, "El objetivo no puede estar vacio");

        this.objetivo = objetivo;
        this.ejercicios = new ArrayList<>();
        this.fechaCreacion = LocalDate.now();
        this.fechaActualizacion = LocalDate.now();
    }

    private void validarTexto(String texto, String mensajeError){
        if (texto == null || texto.isBlank()){
            throw new IllegalArgumentException(mensajeError);
        }
    }

    public void agregarEjercicio(String ejercicio){
        validarTexto(ejercicio, "El ejercicio no puede estar vacio");

        ejercicios.add(ejercicio);
        fechaActualizacion = LocalDate.now();
    }
    
    public void actualizarObjetivo(String objetivo){
        validarTexto(objetivo, "El objetivo no puede estar vacio");

        this.objetivo = objetivo;
        fechaActualizacion = LocalDate.now();
    }
    
    public List<String> getEjercicios(){
        return Collections.unmodifiableList(new ArrayList<>(ejercicios));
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
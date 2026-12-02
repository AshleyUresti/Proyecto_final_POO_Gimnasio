package poofitness.modelo.actividades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import poofitness.modelo.personas.Entrenador;
import poofitness.modelo.personas.Socio;

public class ClaseGrupal {
    private static int contadorClases = 0;
    private final int idClase;

    private TipoClase tipo;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;

    private EstadoClase estado;

    private Entrenador entrenador;
    private List<Socio> inscritos;

    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern(
            "dd/MM/yyyy hh:mm a",
            Locale.forLanguageTag("es-MX")
        );

    public ClaseGrupal(TipoClase tipo, LocalDateTime horaInicio,
        LocalDateTime horaFin){
            if (tipo == null) {
                throw new IllegalArgumentException("El tipo de clase no puede ser nulo");
            }
            if (horaInicio == null) {
                throw new IllegalArgumentException("La hora de inicio no puede ser nula");
            }
            if (horaFin == null || !horaFin.isAfter(horaInicio)) {
                throw new IllegalArgumentException("La hora final debe ser posterior a la inicial");
            }

            this.idClase = ++contadorClases;
            this.tipo = tipo;
            this.horaInicio = horaInicio;
            this.horaFin = horaFin;
            this.estado = EstadoClase.PROGRAMADA;
            this.entrenador = null;
            this.inscritos = new ArrayList<>();
    }

    public void asignarEntrenador(Entrenador entrenador) {
        validarProgramada();

        if (entrenador == null) {
            throw new IllegalArgumentException("El entrenador es obligatorio");
        }

        this.entrenador = entrenador;
    }

    public void inscribirSocio(Socio socio) {
        validarProgramada();

        if (socio == null) {
            throw new IllegalArgumentException("El socio es obligatorio");
        }
        if (inscritos.contains(socio)) {
            throw new IllegalArgumentException("El socio ya está inscrito en la clase");
        }

        inscritos.add(socio);
    }

    public void modificarHorario(LocalDateTime inicio, LocalDateTime fin){
        validarProgramada();

        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("El horario no puede contener horas nulas");
        }
        if (!fin.isAfter(inicio)) {
            throw new IllegalArgumentException("La hora final debe ser posterior a la inicial");
        }

        this.horaInicio = inicio;
        this.horaFin = fin;
    }

    public void cancelar(){
        if (estado == EstadoClase.CANCELADA) {
            throw new IllegalStateException("La clase ya había sido cancelada con anterioridad");
        }
        this.estado = EstadoClase.CANCELADA;
    }

    public int getIdClase() {
        return idClase;
    }

    public EstadoClase getEstado() {
        return estado;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public List<Socio> getInscritos() {
        return Collections.unmodifiableList(new ArrayList<>(inscritos));
    }

    private void validarProgramada() {
        if (estado != EstadoClase.PROGRAMADA) {
            throw new IllegalStateException("La clase está cancelada");
        }
    }

    @Override
    public String toString(){
        return "Clase grupal #" + idClase +
            "\nTipo: " + tipo +
            "\nHora de inicio: " + horaInicio.format(FORMATO_FECHA) +
            "\nHora de fin: " + horaFin.format(FORMATO_FECHA) +
            "\nEstado: " + estado +
            "\nEntrenador: " + (entrenador == null
                ? "Por asignar" : entrenador.getNombre()) +
            "\nSocios: " + inscritos.size();
    }
}
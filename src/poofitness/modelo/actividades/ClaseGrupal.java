package poofitness.modelo.actividades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ClaseGrupal {
    private static int contadorClases = 0;
    private final int idClase;
    private TipoClase tipo;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;
    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern(
            "dd/MM/YY hh:mm a",
            Locale.forLanguageTag("es-MX")
        );
    private EstadoClase estado;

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

            /* Pendiente por dependencia
            this.entrenador = Pendiente;
            this.socios = new ArrayList<>();
            */
    }

    /* Pendiente por dependencia
    public void asignarEntrenador(Entrenador entrenador)
    public void inscribirSocio(Socio socio)
    */
    public void modificarHorario(LocalDateTime inicio, LocalDateTime fin){
        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("El horario no puede contener horas nulas");
        }
        if (!fin.isAfter(inicio)) {
            throw new IllegalArgumentException("La hora final debe ser posterior a la inicial");
        }
        if (estado == EstadoClase.CANCELADA) {
            throw new IllegalStateException("No se puede modificar el horario de una clase cancelada");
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

    public int getIdClase(){
        return idClase;
    }

    /* Pendiente por dependencia
    public Entrenador getEntrenador()
    public List<Socio> getSocios()
    */
    @Override
    public String toString(){
        return "Clase grupal #" + idClase +
            "\nTipo: " + tipo +
            "\nHora de inicio: " + horaInicio.format(FORMATO_FECHA) +
            "\nHora de fin: " + horaFin.format(FORMATO_FECHA) +
            "\nEstado: " + estado +
            "\nEntrenador: Por asignar" +
            "\nSocios: Por asignar";
    }
}
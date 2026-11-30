package poofitness.modelo.actividades;

import poofitness.modelo.personas.Entrenador;
import poofitness.modelo.personas.Socio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase grupal (yoga o zumba) con horario, un entrenador y socios inscritos.
 * RN-05: tiene hora de inicio y fin. RN-06: un solo entrenador y solo asisten socios.
 */
public class ClaseGrupal {

    // ENCAPSULACION:
    private int idClase;
    private TipoClase tipo;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;
    private EstadoClase estado;
    private Entrenador entrenador;   // instructor (asociacion)
    private List<Socio> inscritos;   // socios inscritos (asociacion)

    public ClaseGrupal(int idClase, TipoClase tipo, LocalDateTime horaInicio, LocalDateTime horaFin) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de clase es obligatorio");
        }
        validarHorario(horaInicio, horaFin);
        this.idClase = idClase;
        this.tipo = tipo;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = EstadoClase.PROGRAMADA;
        this.inscritos = new ArrayList<>();
    }

    /**
     * Asigna el instructor. Una clase solo tiene un entrenador, si ya habia uno se reemplaza (RN-06).
     */
    public void asignarEntrenador(Entrenador entrenador) {
        validarProgramada();
        if (entrenador == null) {
            throw new IllegalArgumentException("El entrenador es obligatorio");
        }
        this.entrenador = entrenador;
    }

    /**
     * Inscribe a un socio en la clase (RN-06: solo los socios pueden asistir).
     */
    public void inscribirSocio(Socio socio) {
        validarProgramada();
        if (socio == null) {
            throw new IllegalArgumentException("El socio es obligatorio");
        }
        if (inscritos.contains(socio)) {
            throw new IllegalArgumentException("El socio ya esta inscrito en la clase");
        }
        inscritos.add(socio);
    }

    public void modificarHorario(LocalDateTime inicio, LocalDateTime fin) {
        validarProgramada();
        validarHorario(inicio, fin);
        this.horaInicio = inicio;
        this.horaFin = fin;
    }

    public void cancelar() {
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

    /**
     * Devuelve los socios inscritos en una lista de solo lectura.
     */
    public List<Socio> getSocios() {
        return Collections.unmodifiableList(inscritos);
    }

    private void validarHorario(LocalDateTime inicio, LocalDateTime fin) {
        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("El horario de inicio y fin es obligatorio");
        }
        if (!fin.isAfter(inicio)) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la de inicio");
        }
    }

    private void validarProgramada() {
        if (estado == EstadoClase.CANCELADA) {
            throw new IllegalStateException("La clase esta cancelada");
        }
    }

    @Override
    public String toString() {
        return "Clase #" + idClase + " [" + tipo
                + ", " + horaInicio + " a " + horaFin
                + ", estado=" + estado
                + ", entrenador=" + (entrenador == null ? "sin asignar" : entrenador.getNombre())
                + ", inscritos=" + inscritos.size() + "]";
    }
}

package poofitness.modelo.personas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import poofitness.modelo.acceso.ResultadoAcceso;
import poofitness.modelo.actividades.PlanEjercicios;
import poofitness.modelo.membresias.Membresia;

/**
 * Cliente con membresia. Accede mientras su membresia este vigente (RN-01).
 */
public class Socio extends Cliente {

    private boolean esEstudiante;
    private boolean credencialVigente;
    private Membresia membresia;      // RN-04: una sola membresia a la vez
    private Entrenador entrenador;    // RN-07: un solo entrenador a la vez
    private PlanEjercicios plan;

    // UML Socio(idCliente: int, nombre: String, telefono: String, fechaRegistro: LocalDate, esEstudiante: boolean)
    public Socio(int idCliente, String nombre, String telefono, LocalDate fechaRegistro, boolean esEstudiante) {
        super(idCliente, nombre, telefono, fechaRegistro);
        this.esEstudiante = esEstudiante;
        this.credencialVigente = false;
    }

    public boolean esEstudiante() {
        return esEstudiante;
    }

    public boolean tieneCredencialVigente() {
        return credencialVigente;
    }

    /**
     * Registra si el socio presento su credencial de estudiante vigente (RN-10).
     * Solo un socio estudiante puede tener credencial.
     */
    public void setCredencialVigente(boolean vigente) {
        if (vigente && !esEstudiante) {
            throw new IllegalStateException("Solo un socio estudiante puede tener credencial vigente");
        }
        this.credencialVigente = vigente;
    }

    public Membresia getMembresia() {
        return membresia;
    }

    /**
     * Vigente si tiene membresia y hoy esta dentro de su periodo (RN-01).
     */
    public boolean tieneMembresiaVigente() {
        return membresia != null && membresia.estaVigente(LocalDate.now());
    }

    /**
     * Contrata una membresia. Solo se permite si no tiene una vigente (RN-04).
     */
    public void contratarMembresia(Membresia membresia) {
        if (membresia == null) {
            throw new IllegalArgumentException("La membresia es obligatoria");
        }
        if (tieneMembresiaVigente()) {
            throw new IllegalStateException("El socio ya tiene una membresia vigente (RN-04)");
        }
        this.membresia = membresia;
    }

    /**
     * Renueva la membresia actual del socio (RF-03). La renovacion queda pendiente de pago.
     */
    public void renovarMembresia() {
        if (membresia == null) {
            throw new IllegalStateException("El socio no tiene membresia que renovar");
        }
        membresia.renovar();
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    /**
     * Asigna un entrenador al socio. Si ya tenia otro, lo reemplaza (RN-07).
     * Mantiene sincronizada la lista de socios de ambos entrenadores.
     */
    public void asignarEntrenador(Entrenador nuevo) {
        if (nuevo == null) {
            throw new IllegalArgumentException("El entrenador es obligatorio");
        }
        if (nuevo == entrenador) {
            return;
        }
        Entrenador anterior = this.entrenador;
        this.entrenador = nuevo;
        if (anterior != null) {
            anterior.quitarSocio(this);
        }
        nuevo.agregarSocio(this);
    }

    /**
     * Uso interno de Entrenador al quitar a este socio de su lista.
     */
    void liberarEntrenador() {
        this.entrenador = null;
    }

    public PlanEjercicios getPlan() {
        return plan;
    }

    public void setPlan(PlanEjercicios plan) {
        if (plan == null) {
            throw new IllegalArgumentException("El plan de ejercicios es obligatorio");
        }
        this.plan = plan;
    }

    @Override
    public ResultadoAcceso verificarAcceso(LocalDateTime fechaHora) {
        if (fechaHora == null) {
            throw new IllegalArgumentException("La fecha y hora es obligatoria");
        }
        if (membresia == null) {
            return new ResultadoAcceso(nombre, obtenerRol(), false, "El socio no tiene membresia");
        }
        if (membresia.estaVigente(fechaHora.toLocalDate())) {
            return new ResultadoAcceso(nombre, obtenerRol(), true,
                    "Membresia " + membresia.getTipo() + " vigente hasta " + membresia.getFechaVencimiento());
        }
        return new ResultadoAcceso(nombre, obtenerRol(), false,
                "Membresia no vigente (vencimiento: " + membresia.getFechaVencimiento() + ")");
    }

    @Override
    public String obtenerRol() {
        return "Socio";
    }

    @Override
    public String toString() {
        return super.toString()
                + " [estudiante=" + (esEstudiante ? "si" : "no")
                + ", membresia=" + (membresia == null ? "ninguna" : membresia.getTipo())
                + ", entrenador=" + (entrenador == null ? "sin asignar" : entrenador.getNombre()) + "]";
    }
}

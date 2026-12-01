package poofitness.modelo.personas;

import java.time.LocalDate;
/**
 * Cliente con membresia. Accede mientras su membresia este vigente (RN-01).
 */
public class Socio extends Cliente {

    private boolean esEstudiante;
    private boolean credencialVigente;

    public Socio(int idCliente, String nombre, String telefono, LocalDate fechaRegistro, boolean esEstudiante) {
        super(idCliente, nombre, telefono, fechaRegistro);
        this.esEstudiante = esEstudiante;
    }
    
    /*
    public boolean esEstudiante()
    public boolean tieneCredencialVigente()
    public void setCredencialVigente(boolean vigente)
    public boolean tieneMembresiaVigente()
    public void contratarMembresia(Membresia membresia)
    public void renovarMembresia(Membresia membresia)
    public void asignarEntrenador(Entrenador entrenador)
    public ResultadoAcceso verificarAcceso(LocalDateTime fechaHora)
    public String obtenerRol()
    public String toString()
    */
}
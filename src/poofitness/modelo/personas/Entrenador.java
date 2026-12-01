package poofitness.modelo.personas;

import java.util.List;

/**
 * Personal que da seguimiento a planes de ejercicio e imparte clases grupales.
 */
public class Entrenador extends Empleado {

    private String especialidad;
    private List<Socio> socios;

    // TODO: lista de socios asignados (RN-07)
    // TODO: clases que imparte (RN-06)

    // UML Entrenador(idEmpleado: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Entrenador(String nombre, String telefono) {
        super(nombre, telefono);
    }

    /* Pendientes del UML
    public String getEspecialidad()
    public void agregarSocio(Socio socio)
    public void quitarSocio(Socio socio)
    public List<Socio> getSocios()
    public String obtenerRol()
    public String toString()
     */
}
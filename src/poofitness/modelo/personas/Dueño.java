package poofitness.modelo.personas;

/**
 * Administra al personal: es el unico que da de alta y asigna personal (RN-09).
 * Hereda directamente de Persona.
 */
public class Dueño extends Persona {

    private int idDueño;

    // UML Dueño(idDueño: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Dueño(String nombre, String telefono) {
        super(nombre, telefono);
    }

    /* Pendientes del UML
    public void darDeAltaEmpleado(Empleado empleado)
    public void asignarEmpleado(Empleado empleado)
    public List<Empleado> consultarEmpleados()
    public void actualizarEmpleado(Empleado empleado)
    public void darDeBajaEmpleado(Empleado empleado)
    public String obtenerRol()
    public String toString()
     */
}
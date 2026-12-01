package poofitness.modelo.personas;

/**
 * Clase abstracta para el personal operativo (Recepcionista y Entrenador).
 */

//HERENCIA:
public abstract class Empleado extends Persona {

    protected int idEmpleado;
    protected boolean activo;

    // UML Empleado(idEmpleado: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Empleado(String nombre, String telefono) {
        super(nombre, telefono);
    }

    /* Pendientes del UML
    public void getIdEmpleado()
    public boolean isActivo()
    public void setActivo(boolean activo)
    public String toString()
     */
}
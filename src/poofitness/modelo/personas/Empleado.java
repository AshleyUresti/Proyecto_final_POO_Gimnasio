package poofitness.modelo.personas;

/**
 * Clase abstracta para el personal operativo (Recepcionista y Entrenador).
 */

//HERENCIA:
public abstract class Empleado extends Persona {

    protected int idEmpleado;
    protected boolean activo;

    public Empleado(String nombre, String telefono) {
        super(nombre, telefono);
    }

    // TODO: atributos y metodos comunes del personal, segun el UML
}
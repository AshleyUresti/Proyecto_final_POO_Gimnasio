package poofitness.modelo.personas;

/**
 * Clase abstracta para el personal operativo (Recepcionista y Entrenador).
 */
public abstract class Empleado extends Persona {

    public Empleado(String nombre, String telefono) {
        super(nombre, telefono);
    }

    // TODO: atributos y metodos comunes del personal, segun el UML
}
package poofitness.modelo.personas;

/**
 * Clase abstracta para quienes usan las instalaciones (Socio y Visitante).
 */

//HERENCIA:
public abstract class Cliente extends Persona {

    protected int idCliente;

    public Cliente(String nombre, String telefono) {
        super(nombre, telefono);
    }

    /**
     * Verifica si el cliente puede ingresar al gimnasio.
     * Polimorfismo: cada tipo de cliente lo resuelve a su manera (RN-01, RN-03).
     */
    public abstract boolean puedeAcceder();
}
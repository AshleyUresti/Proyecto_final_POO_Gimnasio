package poofitness.modelo.promociones;

import poofitness.modelo.personas.Socio;

/**
 * Clase abstracta de las promociones aplicables a una membresia.
 * Es abstracta para poder agregar nuevas promociones sin modificar Membresia.
 */
// ABSTRACCION:
public abstract class Promocion {

    // ENCAPSULACION:
    protected String nombre;

    public Promocion(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Indica si el socio cumple las condiciones de la promocion.
     * Polimorfismo: cada promocion define sus propias condiciones.
     */
    public abstract boolean esAplicable(Socio socio);

    /**
     * Monto que se descuenta del precio. Polimorfismo: cada promocion lo calcula a su manera.
     */
    public abstract double calcularDescuento(double precio);

    /**
     * Precio ya con el descuento aplicado.
     */
    public double calcularPrecioConDescuento(double precio) {
        return precio - calcularDescuento(precio);
    }

    @Override
    public String toString() {
        return nombre;
    }
}

package poofitness.modelo.promociones;

import poofitness.modelo.personas.Socio;

/**
 * Clase abstracta de las promociones aplicables a una membresia.
 * Es abstracta para poder agregar nuevas promociones sin modificar Membresia.
 */
// ABSTRACCION:
public abstract class Promocion {

    // ENCAPSULACION:
    protected final String nombre;

    public Promocion(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la promocion es obligatorio");
        }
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
        if (!Double.isFinite(precio) || precio < 0) {
            throw new IllegalArgumentException("El precio no es valido");
        }
        double descuento = calcularDescuento(precio);

        if (!Double.isFinite(descuento) || descuento < 0 || descuento > precio) {
            throw new IllegalArgumentException("El descuento calculado no es valido: " + descuento);
        }
        return precio - descuento;
    }

    @Override
    public String toString() {
        return nombre;
    }
}

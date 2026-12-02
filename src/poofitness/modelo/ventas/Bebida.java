package poofitness.modelo.ventas;

/**
 * Bebida energetica que se vende en el gimnasio y su control de existencias.
 * RN-08: solo puede venderse si hay existencias.
 */
public class Bebida {

    // ENCAPSULACION:
    private final String nombre;
    private final double precio;
    private int stock;

    public Bebida(String nombre, double precio, int stock) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la bebida es obligatorio");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    /**
     * Indica si queda al menos una unidad disponible (RN-08).
     */
    public boolean hayExistencias() {
        return stock > 0;
    }

    /**
     * Descuenta una unidad del stock; cada venta descuenta una unidad (RN-08).
     */
    public void descontarStock() {
        if (!hayExistencias()) {
            throw new IllegalStateException("No hay existencias de " + nombre);
        }
        stock--;
    }

    /**
     * Agrega unidades al stock.
     */
    public void reabastecer(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a reabastecer debe ser mayor a cero");
        }
        stock += cantidad;
    }

    @Override
    public String toString() {
        return nombre + " - $" + String.format("%.2f", precio) + " (stock: " + stock + ")";
    }
}

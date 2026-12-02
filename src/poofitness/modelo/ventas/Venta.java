package poofitness.modelo.ventas;

import java.time.LocalDateTime;
import poofitness.modelo.personas.Cliente;

/**
 * Venta de una bebida energetica a un cliente (socio o visitante).
 * La venta se crea con su comprador y su bebida, y se concreta con registrar().
 */
public class Venta {

    // ENCAPSULACION:
    private final Cliente cliente;   // comprador (asociacion)
    private final Bebida bebida;     // bebida vendida (asociacion)
    private LocalDateTime fechaHora;
    private final double total;

    public Venta(Cliente cliente, Bebida bebida) {
        if (cliente == null) {
            throw new IllegalArgumentException("La venta requiere un cliente");
        }
        if (bebida == null) {
            throw new IllegalArgumentException("La venta requiere una bebida");
        }
        this.cliente = cliente;
        this.bebida = bebida;
        this.total = bebida.getPrecio();
    }

    /**
     * Concreta la venta: descuenta una unidad del stock (RN-08) y guarda la fecha y hora.
     * Si no hay existencias, la bebida lanza la excepcion y la venta no se registra.
     */
    public void registrar() {
        if (fechaHora != null) {
            throw new IllegalStateException("La venta ya fue registrada");
        }
        bebida.descontarStock();
        fechaHora = LocalDateTime.now();
    }

    public double getTotal() {
        return total;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        String fecha = (fechaHora == null) ? "pendiente" : fechaHora.toString();
        return "Venta [cliente=" + cliente.getNombre()
                + ", bebida=" + bebida.getNombre()
                + ", total=$" + String.format("%.2f", total)
                + ", fecha=" + fecha + "]";
    }
}

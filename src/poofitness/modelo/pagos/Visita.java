package poofitness.modelo.pagos;

import java.time.LocalDate;

/**
 * Visita de un dia de un visitante. Solo da acceso el dia en que se pago (RN-03).
 */
public class Visita {

    // ENCAPSULACION:
    private final LocalDate fecha;
    private final double costo;
    private boolean pagada;
    private Pago pago;

    public Visita(LocalDate fecha, double costo) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de la visita es obligatoria");
        }
        if (!Double.isFinite(costo) || costo <= 0) {
            throw new IllegalArgumentException("El costo debe ser mayor a cero");
        }
        this.fecha = fecha;
        this.costo = costo;
        this.pagada = false;
    }

    /**
     * Registra el pago de la visita. El pago debe cubrir el costo (RF-04).
     */
    public void registrarPago(Pago pago) {
        if (pago == null) {
            throw new IllegalArgumentException("El pago es obligatorio");
        }
        if (pagada) {
            throw new IllegalStateException("La visita ya esta pagada");
        }
        if (pago.getMonto() < costo) {
            throw new IllegalArgumentException("El pago no cubre el costo de la visita");
        }
        this.pago = pago;
        this.pagada = true;
    }

    public boolean estaPagada() {
        return pagada;
    }

    /**
     * Indica si la visita corresponde a la fecha dada.
     */
    public boolean esDelDia(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        return this.fecha.equals(fecha);
    }

    public LocalDate getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Visita [fecha=" + fecha
                + ", costo=$" + String.format("%.2f", costo)
                + ", pagada=" + (pagada ? "si" : "no") + "]";
    }
}

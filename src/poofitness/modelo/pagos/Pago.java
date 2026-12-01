package poofitness.modelo.pagos;

import java.time.LocalDateTime;

/**
 * Registro de un pago (visita, membresia, etc.). La fecha y hora se toman al crearlo.
 */
public class Pago {

    private static int contador = 0;

    // ENCAPSULACION:
    private int idPago;
    private double monto;
    private LocalDateTime fechaPago;
    private String concepto;

    public Pago(double monto, String concepto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
        if (concepto == null || concepto.isBlank()) {
            throw new IllegalArgumentException("El concepto del pago es obligatorio");
        }
        this.idPago = ++contador;
        this.monto = monto;
        this.concepto = concepto;
        this.fechaPago = LocalDateTime.now();
    }

    public double getMonto() {
        return monto;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public String getConcepto() {
        return concepto;
    }

    @Override
    public String toString() {
        return "Pago #" + idPago + " [concepto=" + concepto
                + ", monto=$" + String.format("%.2f", monto)
                + ", fecha=" + fechaPago + "]";
    }
}

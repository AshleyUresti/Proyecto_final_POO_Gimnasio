package poofitness.modelo.membresias;

import java.time.LocalDate;
import poofitness.modelo.promociones.Promocion;

/**
 * Clase abstracta de las membresias (semanal, mensual y anual).
 * Cada tipo define su precio, su vigencia y sus beneficios (RN-02).
 */
// ABSTRACCION:
public abstract class Membresia {

    // ENCAPSULACION:
    protected LocalDate fechaInicio;
    protected LocalDate fechaVencimiento;
    protected boolean pagada;

    public Membresia(LocalDate fechaInicio) {
        if (fechaInicio == null) {
            throw new IllegalArgumentException("La fecha de inicio es obligatoria");
        }
        this.fechaInicio = fechaInicio;
        // Polimorfismo: la fecha de vencimiento depende del tipo de membresia.
        this.fechaVencimiento = calcularVigencia(fechaInicio);
        this.pagada = false;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public boolean isPagada() {
        return pagada;
    }

    /**
     * Marca la membresia como pagada (RF-03).
     */
    public void registrarPago() {
        this.pagada = true;
    }

    /**
     * Vigente si la fecha esta entre el inicio y el vencimiento, ambos incluidos (RN-01).
     */
    public boolean estaVigente(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");

        }
        return !fecha.isBefore(fechaInicio) && !fecha.isAfter(fechaVencimiento);
    }

    /**
     * Renueva la membresia: si aun no vence, la nueva vigencia empieza al vencimiento actual;
     * si ya vencio, empieza hoy. La renovacion queda pendiente de pago.
     */
    public void renovar() {
        LocalDate hoy = LocalDate.now();
        if (fechaVencimiento.isAfter(hoy)) {
            // Aun vigente: se conserva el inicio para que el socio no pierda acceso
            // y el nuevo periodo se cuenta desde el dia siguiente al vencimiento actual.
            this.fechaVencimiento = calcularVigencia(fechaVencimiento.plusDays(1));
        } else {
            this.fechaInicio = hoy;
            this.fechaVencimiento = calcularVigencia(hoy);
        }
        this.pagada = false;
    }

    /**
     * Precio con la promocion aplicada. Si no hay promocion, devuelve el precio normal.
     * Verificar con promocion.esAplicable(socio) antes de llamar a este metodo (RN-10).
     */
    public double calcularPrecioFinal(Promocion promocion) {
        double precio = calcularPrecio();
        if (promocion == null) {
            return precio;
        }
        return promocion.calcularPrecioConDescuento(precio);
    }

    // POLIMORFISMO: cada tipo de membresia resuelve esto a su manera.
    public abstract double calcularPrecio();

    public abstract LocalDate calcularVigencia(LocalDate inicio);

    public abstract String getTipo();

    public abstract String getBeneficios();

    @Override
    public String toString() {
        return "Membresia " + getTipo()
                + " [inicio=" + fechaInicio
                + ", vencimiento=" + fechaVencimiento
                + ", precio=$" + String.format("%.2f", calcularPrecio())
                + ", pagada=" + (pagada ? "si" : "no") + "]";
    }
}

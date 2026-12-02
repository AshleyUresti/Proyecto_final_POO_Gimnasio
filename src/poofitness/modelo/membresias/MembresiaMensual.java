package poofitness.modelo.membresias;

import java.time.LocalDate;

/**
 * Membresia mensual (RN-02).
 */
// HERENCIA:
public class MembresiaMensual extends Membresia {

    private static final double PRECIO_MENSUAL = 450.0;

    public MembresiaMensual(LocalDate fechaInicio) {
        super(fechaInicio);
    }

    @Override
    public double calcularPrecio() {
        return PRECIO_MENSUAL;
    }

    @Override
    public LocalDate calcularVigencia(LocalDate inicio) {
        return inicio.plusMonths(1);
    }

    @Override
    public String getTipo() {
        return "Mensual";
    }

    @Override
    public String getBeneficios() {
        return "Acceso a zona de pesas y cardio y a clases grupales (yoga y zumba) por 1 mes";
    }
}

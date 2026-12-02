package poofitness.modelo.membresias;

import java.time.LocalDate;

/**
 * Membresia anual (RN-02).
 */
// HERENCIA:
public class MembresiaAnual extends Membresia {

    private static final double PRECIO_ANUAL = 4500.0;

    public MembresiaAnual(LocalDate fechaInicio) {
        super(fechaInicio);
    }

    @Override
    public double calcularPrecio() {
        return PRECIO_ANUAL;
    }

    @Override
    public LocalDate calcularVigencia(LocalDate inicio) {
        return inicio.plusYears(1);
    }

    @Override
    public String getTipo() {
        return "Anual";
    }

    @Override
    public String getBeneficios() {
        return "Acceso a zona de pesas y cardio, clases grupales y entrenador personalizado por 1 ano";
    }
}

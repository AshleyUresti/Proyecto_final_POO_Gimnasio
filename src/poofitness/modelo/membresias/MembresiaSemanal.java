package poofitness.modelo.membresias;

import java.time.LocalDate;

/**
 * Membresia semanal (RN-02).
 */
// HERENCIA:
public class MembresiaSemanal extends Membresia {

    private static final double PRECIO_SEMANAL = 150.0;

    public MembresiaSemanal(LocalDate fechaInicio) {
        super(fechaInicio);
    }

    @Override
    public double calcularPrecio() {
        return PRECIO_SEMANAL;
    }

    @Override
    public LocalDate calcularVigencia(LocalDate inicio) {
        return inicio.plusWeeks(1);
    }

    @Override
    public String getTipo() {
        return "Semanal";
    }

    @Override
    public String getBeneficios() {
        return "Acceso a zona de pesas y cardio por 7 dias";
    }
}

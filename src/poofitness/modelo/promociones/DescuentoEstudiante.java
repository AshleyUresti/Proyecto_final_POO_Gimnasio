package poofitness.modelo.promociones;

import poofitness.modelo.personas.Socio;

/**
 * Descuento del 25% en la membresia para socios estudiantes con credencial vigente (RN-10).
 */
// HERENCIA:
public class DescuentoEstudiante extends Promocion {

    private static final double PORCENTAJE = 25.0;

    public DescuentoEstudiante() {
        super("Descuento de estudiante");
    }

    /**
     * Aplica solo si el socio es estudiante y presenta credencial vigente.
     */
    @Override
    public boolean esAplicable(Socio socio) {
        return socio != null && socio.esEstudiante() && socio.tieneCredencialVigente();
    }

    @Override
    public double calcularDescuento(double precio) {
        return precio * PORCENTAJE / 100;
    }

    public double getPorcentaje() {
        return PORCENTAJE;
    }
}

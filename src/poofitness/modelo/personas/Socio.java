package poofitness.modelo.personas;

/**
 * Cliente con membresia. Accede mientras su membresia este vigente (RN-01).
 */
public class Socio extends Cliente {

    // TODO: Membresia membresia;   (una sola vigente a la vez, RN-04)
    // TODO: Entrenador entrenador; (0..1 a la vez, RN-07)

    public Socio(String nombre, String telefono) {
        super(nombre, telefono);
    }

    @Override
    public boolean puedeAcceder() {
        // TODO: verificar que la membresia este vigente
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
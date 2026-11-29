package poofitness.modelo.personas;

/**
 * Cliente que paga una visita por un dia. Solo accede el dia que pago (RN-03).
 */
public class Visitante extends Cliente {

    // TODO: Visita visita; (pago y fecha de la visita)

    public Visitante(String nombre, String telefono) {
        super(nombre, telefono);
    }

    @Override
    public boolean puedeAcceder() {
        // TODO: verificar que la visita este pagada el dia de hoy
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
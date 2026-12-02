package poofitness.modelo.acceso;

/**
 * Resultado de verificar el acceso de un cliente: quien es y si se concede el ingreso.
 */
public class ResultadoAcceso {

    // ENCAPSULACION:
    private final String nombre;
    private final String tipoCliente;
    private final boolean concedido;
    private final String motivo;

    public ResultadoAcceso(String nombre, String tipoCliente, boolean concedido, String motivo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }
        if (tipoCliente == null || tipoCliente.isBlank()) {
            throw new IllegalArgumentException("El tipo de cliente es obligatorio");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("El motivo es obligatorio");
        }
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.concedido = concedido;
        this.motivo = motivo;
    }

    public boolean isConcedido() {
        return concedido;
    }

    public String getMotivo() {
        return motivo;
    }

    @Override
    public String toString() {
        return nombre + " (" + tipoCliente + ") -> "
                + (concedido ? "ACCESO CONCEDIDO" : "ACCESO DENEGADO")
                + " | " + motivo;
    }
}

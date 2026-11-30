package poofitness.modelo.acceso;

/**
 * Resultado de verificar el acceso de un cliente: quien es y si se concede el ingreso.
 */
public class ResultadoAcceso {

    // ENCAPSULACION:
    private String nombre;
    private String tipoCliente;
    private boolean concedido;
    private String motivo;

    public ResultadoAcceso(String nombre, String tipoCliente, boolean concedido, String motivo) {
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

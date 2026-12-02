package poofitness.modelo.personas;

/**
 * Clase abstracta para quienes usan las instalaciones (Socio y Visitante).
 */

//HERENCIA:
public abstract class Cliente extends Persona {

    protected int idCliente;

    // UML Cliente(idCliente: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Cliente(String nombre, String telefono) {
        super(nombre, telefono);
    }

    /* Pendientes del UML
    public void getIdCliente()
    public abstract ResultadoAcceso verificarAcceso(LocalDateTime fechaHora)
    public String toString()
    */
}
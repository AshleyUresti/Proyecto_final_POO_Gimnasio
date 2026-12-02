package poofitness.modelo.personas;

/**
 * Personal que atiende la entrada: registra, cobra y controla el acceso.
 */
public class Recepcionista extends Empleado {

    // UML Recepcionista(idEmpleado: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Recepcionista(String nombre, String telefono) {
        super(nombre, telefono);
    }

    /* Pendientes del UML
    public String getTurno()
    public void setTurno(String turno)
    public String informarHorario()
    public double aplicarDescuento(Membresia membresia, Promocion promocion)
    public String obtenerRol()
    public String toString()
     */
}
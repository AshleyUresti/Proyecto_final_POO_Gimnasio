package poofitness.modelo.personas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import poofitness.modelo.acceso.ResultadoAcceso;

/**
 * Clase abstracta para quienes usan las instalaciones (Socio y Visitante).
 */

//HERENCIA:
public abstract class Cliente extends Persona {

    protected int idCliente;

    // UML Cliente(idCliente: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Cliente(int idCliente, String nombre, String telefono, LocalDate fechaRegistro) {
        super(nombre, telefono, fechaRegistro);
        validarId(idCliente, "El id del cliente debe ser mayor a cero");
        this.idCliente = idCliente;
    }

    public int getIdCliente() {
        return idCliente;
    }

    /**
     * Verifica si el cliente puede ingresar en la fecha y hora dadas.
     * POLIMORFISMO: Socio valida su membresia y Visitante su visita pagada (RF-05).
     */
    public abstract ResultadoAcceso verificarAcceso(LocalDateTime fechaHora);

    @Override
    public String toString() {
        return obtenerRol() + " #" + idCliente + " [nombre=" + nombre
                + ", telefono=" + telefono
                + ", registro=" + fechaRegistro + "]";
    }
}

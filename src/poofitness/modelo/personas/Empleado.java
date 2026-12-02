package poofitness.modelo.personas;

import java.time.LocalDate;

/**
 * Clase abstracta para el personal operativo (Recepcionista y Entrenador).
 */

//HERENCIA:
public abstract class Empleado extends Persona {

    protected int idEmpleado;
    protected boolean activo;

    // UML Empleado(idEmpleado: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Empleado(int idEmpleado, String nombre, String telefono, LocalDate fechaRegistro) {
        super(nombre, telefono, fechaRegistro);
        validarId(idEmpleado, "El id del empleado debe ser mayor a cero");
        this.idEmpleado = idEmpleado;
        this.activo = true;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return obtenerRol() + " #" + idEmpleado + " [nombre=" + nombre
                + ", telefono=" + telefono
                + ", registro=" + fechaRegistro
                + ", activo=" + (activo ? "si" : "no") + "]";
    }
}

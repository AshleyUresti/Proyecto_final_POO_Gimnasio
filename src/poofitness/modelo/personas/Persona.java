package poofitness.modelo.personas;

import java.time.LocalDate;

/**
 * Clase base abstracta de todas las personas del sistema.
 * Concentra los datos comunes (herencia).
 */

// ABSTRACCIÓN:
public abstract class Persona {

    protected String nombre;
    protected String telefono;
    protected LocalDate fechaRegistro;

    // UML Persona(nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Persona(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.fechaRegistro = LocalDate.now();
    }

    //ENCAPSULACIÓN:
    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /* Pendientes del UML
    public abstract String obtenerRol()
    public String toString()
     */
}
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

    public Persona(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.fechaRegistro = LocalDate.now();
    }

    //ENCAPSULACIÓN:
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }
}
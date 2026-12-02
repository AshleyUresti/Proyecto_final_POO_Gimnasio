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
    public Persona(String nombre, String telefono, LocalDate fechaRegistro) {
        validarTexto(nombre, "El nombre es obligatorio");
        validarTexto(telefono, "El telefono es obligatorio");
        if (fechaRegistro == null) {
            throw new IllegalArgumentException("La fecha de registro es obligatoria");
        }
        this.nombre = nombre.trim();
        this.telefono = telefono.trim();
        this.fechaRegistro = fechaRegistro;
    }

    protected static void validarTexto(String texto, String mensajeError) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    protected static void validarId(int id, String mensajeError) {
        if (id <= 0) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    //ENCAPSULACIÓN:
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        validarTexto(nombre, "El nombre es obligatorio");
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        validarTexto(telefono, "El telefono es obligatorio");
        this.telefono = telefono.trim();
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    // POLIMORFISMO: cada tipo de persona declara su propio rol.
    public abstract String obtenerRol();

    @Override
    public String toString() {
        return obtenerRol() + " [nombre=" + nombre
                + ", telefono=" + telefono
                + ", registro=" + fechaRegistro + "]";
    }
}

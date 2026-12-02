package poofitness.modelo.personas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Personal que da seguimiento a planes de ejercicio e imparte clases grupales.
 * Puede atender a varios socios (RN-07). Las clases que imparte se registran en ClaseGrupal (RN-06).
 */
public class Entrenador extends Empleado {

    private String especialidad;
    private List<Socio> socios;

    // UML Entrenador(idEmpleado: int, nombre: String, telefono: String, fechaRegistro: LocalDate, especialidad: String)
    public Entrenador(int idEmpleado, String nombre, String telefono, LocalDate fechaRegistro, String especialidad) {
        super(idEmpleado, nombre, telefono, fechaRegistro);
        validarTexto(especialidad, "La especialidad es obligatoria");
        this.especialidad = especialidad.trim();
        this.socios = new ArrayList<>();
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        validarTexto(especialidad, "La especialidad es obligatoria");
        this.especialidad = especialidad.trim();
    }

    /**
     * Agrega un socio a la lista del entrenador (RN-07).
     * Si el socio tenia otro entrenador, Socio.asignarEntrenador se encarga de reasignarlo.
     */
    public void agregarSocio(Socio socio) {
        if (socio == null) {
            throw new IllegalArgumentException("El socio es obligatorio");
        }
        if (socios.contains(socio)) {
            return;
        }
        if (socio.getEntrenador() != this) {
            socio.asignarEntrenador(this);
            return;
        }
        socios.add(socio);
    }

    public void quitarSocio(Socio socio) {
        if (socio == null) {
            throw new IllegalArgumentException("El socio es obligatorio");
        }
        if (socios.remove(socio) && socio.getEntrenador() == this) {
            socio.liberarEntrenador();
        }
    }

    /**
     * Devuelve una copia de solo lectura de los socios asignados.
     */
    public List<Socio> getSocios() {
        return Collections.unmodifiableList(new ArrayList<>(socios));
    }

    @Override
    public String obtenerRol() {
        return "Entrenador";
    }

    @Override
    public String toString() {
        return super.toString() + " [especialidad=" + especialidad + ", socios=" + socios.size() + "]";
    }
}

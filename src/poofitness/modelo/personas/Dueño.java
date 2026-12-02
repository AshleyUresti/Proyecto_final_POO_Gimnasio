package poofitness.modelo.personas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Administra al personal: es el unico que da de alta y asigna personal (RN-09).
 * Hereda directamente de Persona.
 */
public class Dueño extends Persona {

    private int idDueño;
    private List<Empleado> empleados;

    // UML Dueño(idDueño: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Dueño(int idDueño, String nombre, String telefono, LocalDate fechaRegistro) {
        super(nombre, telefono, fechaRegistro);
        validarId(idDueño, "El id del dueño debe ser mayor a cero");
        this.idDueño = idDueño;
        this.empleados = new ArrayList<>();
    }

    public int getIdDueño() {
        return idDueño;
    }

    /**
     * Da de alta a un empleado (RF-06, RN-09). No se permiten ids repetidos.
     */
    public void darDeAltaEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado es obligatorio");
        }
        if (buscarEmpleado(empleado.getIdEmpleado()) != null) {
            throw new IllegalArgumentException("Ya existe un empleado con el id " + empleado.getIdEmpleado());
        }
        empleados.add(empleado);
    }

    /**
     * Asigna a un empleado ya registrado a su puesto, dejandolo activo (RN-09).
     */
    public void asignarEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado es obligatorio");
        }
        Empleado registrado = buscarEmpleado(empleado.getIdEmpleado());
        if (registrado == null) {
            throw new IllegalArgumentException("El empleado no esta dado de alta; use darDeAltaEmpleado");
        }
        registrado.setActivo(true);
    }

    /**
     * Devuelve una copia de la lista de empleados.
     */
    public List<Empleado> consultarEmpleados() {
        return new ArrayList<>(empleados);
    }

    public void actualizarEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado es obligatorio");
        }
        for (int i = 0; i < empleados.size(); i++) {
            if (empleados.get(i).getIdEmpleado() == empleado.getIdEmpleado()) {
                empleados.set(i, empleado);
                return;
            }
        }
        throw new IllegalArgumentException("No existe un empleado con el id " + empleado.getIdEmpleado());
    }

    /**
     * Da de baja a un empleado por id. Si es entrenador, sus socios quedan sin entrenador (RN-07).
     */
    public void darDeBajaEmpleado(int id) {
        Empleado empleado = buscarEmpleado(id);
        if (empleado == null) {
            throw new IllegalArgumentException("No existe un empleado con el id " + id);
        }
        if (empleado instanceof Entrenador) {
            Entrenador entrenador = (Entrenador) empleado;
            for (Socio socio : entrenador.getSocios()) {
                entrenador.quitarSocio(socio);
            }
        }
        empleados.remove(empleado);
    }

    public void darDeBajaEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado es obligatorio");
        }
        darDeBajaEmpleado(empleado.getIdEmpleado());
    }

    private Empleado buscarEmpleado(int id) {
        for (Empleado empleado : empleados) {
            if (empleado.getIdEmpleado() == id) {
                return empleado;
            }
        }
        return null;
    }

    @Override
    public String obtenerRol() {
        return "Dueño";
    }

    @Override
    public String toString() {
        return super.toString() + " [id=" + idDueño + ", empleados=" + empleados.size() + "]";
    }
}

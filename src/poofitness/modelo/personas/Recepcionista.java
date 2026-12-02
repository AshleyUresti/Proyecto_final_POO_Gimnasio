package poofitness.modelo.personas;

import java.time.LocalDate;
import poofitness.modelo.acceso.HorarioAtencion;
import poofitness.modelo.membresias.Membresia;
import poofitness.modelo.promociones.Promocion;

/**
 * Personal que atiende la entrada: registra, cobra y controla el acceso.
 */
public class Recepcionista extends Empleado {

    private String turno;

    // UML Recepcionista(idEmpleado: int, nombre: String, telefono: String, fechaRegistro: LocalDate, turno: String)
    public Recepcionista(int idEmpleado, String nombre, String telefono, LocalDate fechaRegistro, String turno) {
        super(idEmpleado, nombre, telefono, fechaRegistro);
        validarTexto(turno, "El turno es obligatorio");
        this.turno = turno.trim();
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        validarTexto(turno, "El turno es obligatorio");
        this.turno = turno.trim();
    }

    /**
     * Informa el horario de atencion del gimnasio (RF-11).
     */
    public String informarHorario() {
        return new HorarioAtencion().consultarHorario();
    }

    /**
     * Precio de la membresia con la promocion aplicada (RF-10).
     * Antes de llamarlo hay que verificar promocion.esAplicable(socio) (RN-10).
     */
    public double aplicarDescuento(Membresia membresia, Promocion promocion) {
        if (membresia == null) {
            throw new IllegalArgumentException("La membresia es obligatoria");
        }
        return membresia.calcularPrecioFinal(promocion);
    }

    @Override
    public String obtenerRol() {
        return "Recepcionista";
    }

    @Override
    public String toString() {
        return super.toString() + " [turno=" + turno + "]";
    }
}

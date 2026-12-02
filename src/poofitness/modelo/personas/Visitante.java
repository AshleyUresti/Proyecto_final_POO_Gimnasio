package poofitness.modelo.personas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import poofitness.modelo.acceso.ResultadoAcceso;
import poofitness.modelo.pagos.Visita;

/**
 * Cliente que paga una visita por un dia. Solo accede el dia que pago (RN-03).
 */
public class Visitante extends Cliente {

    // COMPOSICION: las visitas pertenecen al visitante.
    protected List<Visita> visitas;

    // UML Visitante(idCliente: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Visitante(int idCliente, String nombre, String telefono, LocalDate fechaRegistro) {
        super(idCliente, nombre, telefono, fechaRegistro);
        this.visitas = new ArrayList<>();
    }

    public void registrarVisita(Visita visita) {
        if (visita == null) {
            throw new IllegalArgumentException("La visita es obligatoria");
        }
        visitas.add(visita);
    }

    /**
     * Indica si el visitante tiene una visita pagada en la fecha dada (RN-03).
     */
    public boolean tieneVisitaPagada(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        for (Visita visita : visitas) {
            if (visita.esDelDia(fecha) && visita.estaPagada()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve una copia de solo lectura de las visitas registradas.
     */
    public List<Visita> getVisitas() {
        return Collections.unmodifiableList(new ArrayList<>(visitas));
    }

    @Override
    public ResultadoAcceso verificarAcceso(LocalDateTime fechaHora) {
        if (fechaHora == null) {
            throw new IllegalArgumentException("La fecha y hora es obligatoria");
        }
        if (tieneVisitaPagada(fechaHora.toLocalDate())) {
            return new ResultadoAcceso(nombre, obtenerRol(), true, "Visita pagada el dia de hoy");
        }
        return new ResultadoAcceso(nombre, obtenerRol(), false, "No tiene una visita pagada el dia de hoy");
    }

    @Override
    public String obtenerRol() {
        return "Visitante";
    }

    @Override
    public String toString() {
        return super.toString() + " [visitas=" + visitas.size() + "]";
    }
}

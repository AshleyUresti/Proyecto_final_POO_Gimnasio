package poofitness.modelo.personas;

import poofitness.modelo.pagos.Visita;

import java.util.List;
import java.time.LocalDate;

/**
 * Cliente que paga una visita por un dia. Solo accede el dia que pago (RN-03).
 */
public class Visitante extends Cliente {

    protected List<Visita> visitas;
    
    // UML Visitante(idCliente: int, nombre: String, telefono: String, fechaRegistro: LocalDate)
    public Visitante(int idCliente, String nombre, String telefono, LocalDate fechaRegistro) {
        super(idCliente, nombre, telefono, fechaRegistro);
    }

    /* Pendientes del UML
    public void registrarVisita(Visita visita)
    public boolean tieneVisitaPagada(LocalDate fecha)
    public List<Visita> getVisitas()
    public ResultadoAcceso verificarAcceso(LocalDateTime fechaHora)
    public String obtenerRol()
    public String toString()
     */
}
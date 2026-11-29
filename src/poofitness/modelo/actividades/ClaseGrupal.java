package poofitness.modelo.actividades;

import java.time.LocalDateTime;

public class ClaseGrupal {
    private int idClase;
    private TipoClase tipo;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;
    private EstadoClase estado;

    public ClaseGrupal(int idClase, TipoClase tipo, LocalDateTime horaInicio,
        LocalDateTime horaFin, EstadoClase estadoClase){
            this.idClase = idClase;
            this.tipo = tipo;
            this.horaInicio = horaInicio;
            this.horaFin = horaFin;
            this.estado = estado;
    }

    // public void asignarEntrenador(Entrenador entrenador)
    // public void inscribirSocio(Socio socio)
    // public void modificarHorario(LocalDateTime inicio, LocalDateTime fin)
    // public void cancelar()
    // public Entrenador getEntrenador()
    // public List<Socio> getSocios()
    // public Sting toString() --> @Override
}
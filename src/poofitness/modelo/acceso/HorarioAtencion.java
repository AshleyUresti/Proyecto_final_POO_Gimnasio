package poofitness.modelo.acceso;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Horario de atencion del gimnasio.
 * Entre semana: 07:00 a 22:00 hrs. Fines de semana y festivos: 08:00 a 15:00 hrs.
 */
public class HorarioAtencion {

    // ENCAPSULACION:
    private final LocalTime aperturaEntreSemana;
    private final LocalTime cierreEntreSemana;
    private final LocalTime aperturaFinSemana;
    private final LocalTime cierreFinSemana;

    public HorarioAtencion() {
        this.aperturaEntreSemana = LocalTime.of(7, 0);
        this.cierreEntreSemana = LocalTime.of(22, 0);
        this.aperturaFinSemana = LocalTime.of(8, 0);
        this.cierreFinSemana = LocalTime.of(15, 0);
    }

    /**
     * Indica si el gimnasio esta abierto en la fecha y hora dada.
     * Sabados, domingos y festivos usan el horario de fin de semana.
     * A la hora exacta de cierre ya se considera cerrado.
     */
    public boolean estaAbierto(LocalDateTime fechaHora, boolean esFestivo) {
        if (fechaHora == null) {
            throw new IllegalArgumentException("La fecha y hora es obligatoria");
        }
        DayOfWeek dia = fechaHora.getDayOfWeek();
        boolean horarioReducido = esFestivo
                || dia == DayOfWeek.SATURDAY
                || dia == DayOfWeek.SUNDAY;

        LocalTime apertura = horarioReducido ? aperturaFinSemana : aperturaEntreSemana;
        LocalTime cierre = horarioReducido ? cierreFinSemana : cierreEntreSemana;
        LocalTime hora = fechaHora.toLocalTime();

        return !hora.isBefore(apertura) && hora.isBefore(cierre);
    }

    /**
     * Devuelve el horario de atencion en texto (RF-11).
     */
    public String consultarHorario() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
        return "Entre semana: " + aperturaEntreSemana.format(formato)
                + " a " + cierreEntreSemana.format(formato) + " hrs.\n"
                + "Fines de semana y festivos: " + aperturaFinSemana.format(formato)
                + " a " + cierreFinSemana.format(formato) + " hrs.";
    }

    @Override
    public String toString() {
        return consultarHorario();
    }
}

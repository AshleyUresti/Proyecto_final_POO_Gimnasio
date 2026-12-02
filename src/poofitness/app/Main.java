package poofitness.app;

import poofitness.modelo.gestion.Gimnasio;
import poofitness.modelo.personas.Dueño;

import java.time.LocalDate;

/**
 * Punto de entrada del sistema POO Fitness.
 * Crea el gimnasio y el Dueño, y arranca el menu de consola.
 */
public class Main {

    public static void main(String[] args) {
        Gimnasio gimnasio = new Gimnasio("POO Fitness", "Coatzacoalcos");
        Dueño dueño = new Dueño(1, "Dueño de POO Fitness", "0000000000", LocalDate.now());

        MenuConsola menu = new MenuConsola(gimnasio, dueño);
        menu.iniciar();
    }
}

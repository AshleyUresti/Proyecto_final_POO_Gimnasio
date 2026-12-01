package poofitness.app;

import poofitness.modelo.gestion.Gimnasio;
import poofitness.modelo.personas.Dueno;

import java.time.LocalDate;

/**
 * Punto de entrada del sistema POO Fitness.
 * Crea el gimnasio y el dueno, y arranca el menu de consola.
 */
public class Main {

    public static void main(String[] args) {
        Gimnasio gimnasio = new Gimnasio("POO Fitness", "Coatzacoalcos");
        Dueno dueno = new Dueno(1, "Dueno de POO Fitness", "0000000000", LocalDate.now());

        MenuConsola menu = new MenuConsola(gimnasio, dueno);
        menu.iniciar();
    }
}

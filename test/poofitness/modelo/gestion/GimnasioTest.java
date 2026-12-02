package poofitness.modelo.gestion;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import poofitness.modelo.actividades.ClaseGrupal;
import poofitness.modelo.actividades.EstadoClase;
import poofitness.modelo.actividades.TipoClase;
import poofitness.modelo.pagos.Visita;
import poofitness.modelo.personas.Socio;
import poofitness.modelo.personas.Visitante;
import poofitness.modelo.ventas.Bebida;
import poofitness.modelo.ventas.Venta;

class GimnasioTest {

    private final LocalDate hoy = LocalDate.now();

    private Gimnasio crearGimnasio() {
        return new Gimnasio("Fitness Center", "Coatzacoalcos");
    }

    private Socio crearSocio(int id) {
        return new Socio(
                id, "Socio " + id, "9211234567", hoy, false
        );
    }

    private Visitante crearVisitante(int id) {
        return new Visitante(
                id, "Visitante " + id, "9211234567", hoy
        );
    }

    private ClaseGrupal crearClase() {
        return new ClaseGrupal(
                TipoClase.YOGA,
                LocalDateTime.of(2026, 12, 5, 10, 0),
                LocalDateTime.of(2026, 12, 5, 11, 0)
        );
    }

    // ---------- Constructor ----------

    @Test
    void crearGimnasioCorrectamente() {
        Gimnasio gimnasio = crearGimnasio();

        assertEquals(
                "Fitness Center (Coatzacoalcos)",
                gimnasio.toString()
        );
    }

    @Test
    void rechazarNombreNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Gimnasio(null, "Coatzacoalcos"));
    }

    @Test
    void rechazarNombreVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Gimnasio(" ", "Coatzacoalcos"));
    }

    @Test
    void rechazarUbicacionNula() {
        assertThrows(IllegalArgumentException.class,
                () -> new Gimnasio("Fitness Center", null));
    }

    @Test
    void rechazarUbicacionVacia() {
        assertThrows(IllegalArgumentException.class,
                () -> new Gimnasio("Fitness Center", " "));
    }

    // ---------- Socios ----------

    @Test
    void registrarSocioCorrectamente() {
        Gimnasio gimnasio = crearGimnasio();
        Socio socio = crearSocio(1);

        gimnasio.registrarSocio(socio);

        assertSame(socio, gimnasio.consultarSocio(1));
    }

    @Test
    void rechazarSocioNulo() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.registrarSocio(null));
    }

    @Test
    void rechazarSocioDuplicado() {
        Gimnasio gimnasio = crearGimnasio();

        gimnasio.registrarSocio(crearSocio(1));

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.registrarSocio(crearSocio(1)));
    }

    @Test
    void consultarSocioInexistente() {
        Gimnasio gimnasio = crearGimnasio();

        assertNull(gimnasio.consultarSocio(99));
    }

    @Test
    void actualizarSocioExistente() {
        Gimnasio gimnasio = crearGimnasio();
        Socio original = crearSocio(1);
        Socio actualizado = new Socio(
                1, "Nombre actualizado", "9217654321", hoy, false
        );

        gimnasio.registrarSocio(original);
        gimnasio.actualizarSocio(actualizado);

        assertSame(actualizado, gimnasio.consultarSocio(1));
        assertEquals(
                "Nombre actualizado",
                gimnasio.consultarSocio(1).getNombre()
        );
    }

    @Test
    void rechazarActualizarSocioNulo() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.actualizarSocio(null));
    }

    @Test
    void rechazarActualizarSocioInexistente() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.actualizarSocio(crearSocio(1)));
    }

    @Test
    void darDeBajaSocioCorrectamente() {
        Gimnasio gimnasio = crearGimnasio();
        gimnasio.registrarSocio(crearSocio(1));

        gimnasio.darDeBajaSocio(1);

        assertNull(gimnasio.consultarSocio(1));
    }

    @Test
    void rechazarDarDeBajaSocioInexistente() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.darDeBajaSocio(99));
    }

    // ---------- Visitantes ----------

    @Test
    void registrarVisitanteYVisita() {
        Gimnasio gimnasio = crearGimnasio();
        Visitante visitante = crearVisitante(1);
        Visita visita = new Visita(hoy, 100);

        Visitante registrado = gimnasio.registrarVisita(
                visitante, visita
        );

        assertSame(visitante, registrado);
        assertSame(visitante, gimnasio.consultarVisitante(1));
        assertEquals(1, registrado.getVisitas().size());
    }

    @Test
    void agregarVisitaAVisitanteExistente() {
        Gimnasio gimnasio = crearGimnasio();
        Visitante visitante = crearVisitante(1);

        gimnasio.registrarVisita(
                visitante, new Visita(hoy, 100)
        );

        Visitante resultado = gimnasio.registrarVisita(
                crearVisitante(1),
                new Visita(hoy.plusDays(1), 100)
        );

        assertSame(visitante, resultado);
        assertEquals(2, resultado.getVisitas().size());
    }

    @Test
    void rechazarVisitanteNuloAlRegistrarVisita() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.registrarVisita(
                        null, new Visita(hoy, 100)
                ));
    }

    @Test
    void rechazarVisitaNulaAlRegistrar() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.registrarVisita(
                        crearVisitante(1), null
                ));
    }

    @Test
    void consultarVisitanteInexistente() {
        Gimnasio gimnasio = crearGimnasio();

        assertNull(gimnasio.consultarVisitante(99));
    }

    // ---------- Clases grupales ----------

    @Test
    void crearClaseCorrectamente() {
        Gimnasio gimnasio = crearGimnasio();
        ClaseGrupal clase = crearClase();

        gimnasio.crearClase(clase);

        assertSame(clase, gimnasio.consultarClase(clase.getIdClase()));
    }

    @Test
    void rechazarClaseNula() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.crearClase(null));
    }

    @Test
    void rechazarClaseDuplicada() {
        Gimnasio gimnasio = crearGimnasio();
        ClaseGrupal clase = crearClase();

        gimnasio.crearClase(clase);

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.crearClase(clase));
    }

    @Test
    void consultarClaseInexistente() {
        Gimnasio gimnasio = crearGimnasio();

        assertNull(gimnasio.consultarClase(99));
    }

    @Test
    void devolverCopiaDeClases() {
        Gimnasio gimnasio = crearGimnasio();
        gimnasio.crearClase(crearClase());

        var clases = gimnasio.consultarClases();
        clases.clear();

        assertEquals(1, gimnasio.consultarClases().size());
    }

    @Test
    void cancelarClaseCorrectamente() {
        Gimnasio gimnasio = crearGimnasio();
        ClaseGrupal clase = crearClase();
        gimnasio.crearClase(clase);

        gimnasio.cancelarClase(clase.getIdClase());

        assertEquals(EstadoClase.CANCELADA, clase.getEstado());
    }

    @Test
    void rechazarCancelarClaseConIdCero() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.cancelarClase(0));
    }

    @Test
    void rechazarCancelarClaseConIdNegativo() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.cancelarClase(-1));
    }

    @Test
    void rechazarCancelarClaseInexistente() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.cancelarClase(999));
    }

    @Test
    void consultarHorarioSinClases() {
        Gimnasio gimnasio = crearGimnasio();

        assertTrue(
                gimnasio.consultarHorarioClases()
                        .contains("No hay clases grupales programadas")
        );
    }

    @Test
    void consultarHorarioConClases() {
        Gimnasio gimnasio = crearGimnasio();
        gimnasio.crearClase(crearClase());

        assertTrue(
                gimnasio.consultarHorarioClases()
                        .contains("YOGA")
        );
    }

    // ---------- Horario de atención ----------

    @Test
    void consultarHorarioDeAtencion() {
        Gimnasio gimnasio = crearGimnasio();

        assertNotNull(gimnasio.consultarHorario());
        assertFalse(gimnasio.consultarHorario().isBlank());
    }


    // ---------- Bebidas y ventas ----------

    @Test
    void registrarBebidaCorrectamente() {
        Gimnasio gimnasio = crearGimnasio();
        Bebida bebida = new Bebida("Energetica", 25.50, 10);

        gimnasio.registrarBebida(bebida);

        assertEquals(1, gimnasio.consultarStock().size());
        assertSame(bebida, gimnasio.consultarStock().get(0));
    }

    @Test
    void rechazarBebidaNula() {
        Gimnasio gimnasio = crearGimnasio();

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.registrarBebida(null));
    }

    @Test
    void rechazarBebidaDuplicada() {
        Gimnasio gimnasio = crearGimnasio();

        gimnasio.registrarBebida(
                new Bebida("Energetica", 25.50, 10)
        );

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.registrarBebida(
                        new Bebida("Energetica", 30.00, 5)
                ));
    }

    @Test
    void rechazarBebidaDuplicadaSinImportarMayusculas() {
        Gimnasio gimnasio = crearGimnasio();

        gimnasio.registrarBebida(
                new Bebida("Energetica", 25.50, 10)
        );

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.registrarBebida(
                        new Bebida("ENERGETICA", 25.50, 5)
                ));
    }

    @Test
    void consultarInventarioVacio() {
        Gimnasio gimnasio = crearGimnasio();

        assertTrue(gimnasio.consultarStock().isEmpty());
    }

    @Test
    void devolverCopiaDelInventario() {
        Gimnasio gimnasio = crearGimnasio();

        gimnasio.registrarBebida(
                new Bebida("Energetica", 25.50, 10)
        );

        var inventario = gimnasio.consultarStock();
        inventario.clear();

        assertEquals(1, gimnasio.consultarStock().size());
    }

    @Test
    void venderBebidaCorrectamente() {
        Gimnasio gimnasio = crearGimnasio();
        Socio socio = crearSocio(10);
        Bebida bebida = new Bebida("Energetica", 25.50, 10);

        gimnasio.registrarBebida(bebida);

        Venta venta = gimnasio.venderBebida(socio, bebida);

        assertNotNull(venta);
        assertEquals(25.50, venta.getTotal());
        assertNotNull(venta.getFechaHora());
        assertEquals(9, bebida.getStock());
    }

    @Test
    void venderBebidaAVisitante() {
        Gimnasio gimnasio = crearGimnasio();
        Visitante visitante = crearVisitante(20);
        Bebida bebida = new Bebida("Energetica", 25.50, 5);

        gimnasio.registrarBebida(bebida);

        Venta venta = gimnasio.venderBebida(visitante, bebida);

        assertNotNull(venta);
        assertEquals(4, bebida.getStock());
    }

    @Test
    void rechazarVentaConClienteNulo() {
        Gimnasio gimnasio = crearGimnasio();
        Bebida bebida = new Bebida("Energetica", 25.50, 10);

        gimnasio.registrarBebida(bebida);

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.venderBebida(null, bebida));

        assertEquals(10, bebida.getStock());
    }

    @Test
    void rechazarVentaConBebidaNula() {
        Gimnasio gimnasio = crearGimnasio();
        Socio socio = crearSocio(10);

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.venderBebida(socio, null));
    }

    @Test
    void rechazarVentaDeBebidaNoRegistrada() {
        Gimnasio gimnasio = crearGimnasio();
        Socio socio = crearSocio(10);
        Bebida bebida = new Bebida("Energetica", 25.50, 10);

        assertThrows(IllegalArgumentException.class,
                () -> gimnasio.venderBebida(socio, bebida));

        assertEquals(10, bebida.getStock());
    }

    @Test
    void rechazarVentaSinExistencias() {
        Gimnasio gimnasio = crearGimnasio();
        Socio socio = crearSocio(10);
        Bebida bebida = new Bebida("Energetica", 25.50, 0);

        gimnasio.registrarBebida(bebida);

        assertThrows(IllegalStateException.class,
                () -> gimnasio.venderBebida(socio, bebida));

        assertEquals(0, bebida.getStock());
    }

    @Test
    void permitirVariasVentasHastaAgotarStock() {
        Gimnasio gimnasio = crearGimnasio();
        Socio socio = crearSocio(10);
        Bebida bebida = new Bebida("Energetica", 25.50, 2);

        gimnasio.registrarBebida(bebida);

        gimnasio.venderBebida(socio, bebida);
        gimnasio.venderBebida(socio, bebida);

        assertEquals(0, bebida.getStock());

        assertThrows(IllegalStateException.class,
                () -> gimnasio.venderBebida(socio, bebida));
    }

}
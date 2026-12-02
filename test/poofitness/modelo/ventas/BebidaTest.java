package poofitness.modelo.ventas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class BebidaTest {

    private Bebida crearBebida() {
        return new Bebida("Energetica", 25.50, 10);
    }

    // CONSTRUCTOR

    @Test
    void crearBebidaCorrectamente() {
        Bebida bebida = crearBebida();

        assertEquals("Energetica", bebida.getNombre());
        assertEquals(25.50, bebida.getPrecio());
        assertEquals(10, bebida.getStock());
    }

    @Test
    void rechazarNombreNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bebida(null, 25.50, 10));
    }

    @Test
    void rechazarNombreVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bebida("", 25.50, 10));
    }

    @Test
    void rechazarNombreEnBlanco() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bebida("   ", 25.50, 10));
    }

    @Test
    void rechazarPrecioCero() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bebida("Energetica", 0, 10));
    }

    @Test
    void rechazarPrecioNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bebida("Energetica", -10, 10));
    }

    @Test
    void rechazarStockNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Bebida("Energetica", 25.50, -1));
    }

    @Test
    void permitirStockInicialCero() {
        Bebida bebida = new Bebida("Energetica", 25.50, 0);

        assertEquals(0, bebida.getStock());
        assertFalse(bebida.hayExistencias());
    }

    // EXISTENCIAS

    @Test
    void indicarQueHayExistencias() {
        Bebida bebida = crearBebida();

        assertTrue(bebida.hayExistencias());
    }

    @Test
    void indicarQueNoHayExistencias() {
        Bebida bebida = new Bebida("Energetica", 25.50, 0);

        assertFalse(bebida.hayExistencias());
    }

    @Test
    void descontarUnaUnidadDelStock() {
        Bebida bebida = crearBebida();

        bebida.descontarStock();

        assertEquals(9, bebida.getStock());
    }

    @Test
    void rechazarDescuentoSinExistencias() {
        Bebida bebida = new Bebida("Energetica", 25.50, 0);

        assertThrows(IllegalStateException.class,
                () -> bebida.descontarStock());

        assertEquals(0, bebida.getStock());
    }

    // REABASTECIMIENTO

    @Test
    void reabastecerStockCorrectamente() {
        Bebida bebida = crearBebida();

        bebida.reabastecer(5);

        assertEquals(15, bebida.getStock());
    }

    @Test
    void rechazarReabastecimientoConCero() {
        Bebida bebida = crearBebida();

        assertThrows(IllegalArgumentException.class,
                () -> bebida.reabastecer(0));

        assertEquals(10, bebida.getStock());
    }

    @Test
    void rechazarReabastecimientoNegativo() {
        Bebida bebida = crearBebida();

        assertThrows(IllegalArgumentException.class,
                () -> bebida.reabastecer(-5));

        assertEquals(10, bebida.getStock());
    }

    // TOSTRING

    @Test
    void representarBebidaComoTexto() {
        Bebida bebida = crearBebida();

        assertEquals(
                "Energetica - $25.50 (stock: 10)",
                bebida.toString()
        );
    }
}
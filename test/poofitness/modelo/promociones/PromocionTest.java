package poofitness.modelo.promociones;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import poofitness.modelo.personas.Socio;

class PromocionTest {

    private Promocion crearPromocion(String nombre, double descuento) {
        return new Promocion(nombre) {

            @Override
            public boolean esAplicable(Socio socio) {
                return true;
            }

            @Override
            public double calcularDescuento(double precio) {
                return descuento;
            }
        };
    }

    @Test
    void rechazarNombreNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> crearPromocion(null, 0));
    }

    @Test
    void rechazarNombreVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> crearPromocion(" ", 0));
    }

    @Test
    void calcularPrecioSinDescuento() {
        Promocion promocion = crearPromocion("Sin descuento", 0);

        assertEquals(450.0,
                promocion.calcularPrecioConDescuento(450.0), 0.001);
    }

    @Test
    void aceptarPrecioCero() {
        Promocion promocion = crearPromocion("Prueba", 0);

        assertEquals(0.0,
                promocion.calcularPrecioConDescuento(0), 0.001);
    }

    @Test
    void rechazarPrecioNegativo() {
        Promocion promocion = crearPromocion("Prueba", 0);

        assertThrows(IllegalArgumentException.class,
                () -> promocion.calcularPrecioConDescuento(-100));
    }

    @Test
    void rechazarPrecioNaN() {
        Promocion promocion = crearPromocion("Prueba", 0);

        assertThrows(IllegalArgumentException.class,
                () -> promocion.calcularPrecioConDescuento(Double.NaN));
    }

    @Test
    void rechazarPrecioInfinito() {
        Promocion promocion = crearPromocion("Prueba", 0);

        assertThrows(IllegalArgumentException.class,
                () -> promocion.calcularPrecioConDescuento(Double.POSITIVE_INFINITY));
    }

    @Test
    void rechazarDescuentoMayorAlPrecio() {
        Promocion promocion = crearPromocion("Descuento inválido", 500);

        assertThrows(IllegalArgumentException.class,
                () -> promocion.calcularPrecioConDescuento(450));
    }

    @Test
    void rechazarDescuentoNegativo() {
        Promocion promocion = crearPromocion("Descuento inválido", -50);

        assertThrows(IllegalArgumentException.class,
                () -> promocion.calcularPrecioConDescuento(450));
    }

    @Test
    void rechazarDescuentoNaN() {
        Promocion promocion = crearPromocion("Descuento inválido", Double.NaN);

        assertThrows(IllegalArgumentException.class,
                () -> promocion.calcularPrecioConDescuento(450));
    }
}
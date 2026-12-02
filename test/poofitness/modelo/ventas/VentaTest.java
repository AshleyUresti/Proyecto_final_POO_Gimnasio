package poofitness.modelo.ventas;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import poofitness.modelo.personas.Socio;

class VentaTest {

    private Bebida crearBebida() {
        return new Bebida("Energetica", 25.50, 10);
    }

    private Socio crearSocio() {
        return new Socio(
                1,
                "Carlos",
                "9211234567",
                LocalDate.now(),
                false
        );
    }

    // CONSTRUCTOR

    @Test
    void crearVentaCorrectamente() {
        Venta venta = new Venta(crearSocio(), crearBebida());

        assertNotNull(venta);
        assertEquals(25.50, venta.getTotal());
    }

    @Test
    void rechazarClienteNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Venta(null, crearBebida()));
    }

    @Test
    void rechazarBebidaNula() {
        assertThrows(IllegalArgumentException.class,
                () -> new Venta(crearSocio(), null));
    }

    @Test
    void obtenerTotalDeLaVenta() {
        Venta venta = new Venta(crearSocio(), crearBebida());

        assertEquals(25.50, venta.getTotal());
    }

    @Test
    void fechaInicialmenteNula() {
        Venta venta = new Venta(crearSocio(), crearBebida());

        assertNull(venta.getFechaHora());
    }

    // REGISTRO

    @Test
    void registrarVentaCorrectamente() {
        Venta venta = new Venta(crearSocio(), crearBebida());

        venta.registrar();

        assertNotNull(venta.getFechaHora());
    }

    @Test
    void descontarStockAlRegistrarVenta() {
        Bebida bebida = crearBebida();
        Venta venta = new Venta(crearSocio(), bebida);

        venta.registrar();

        assertEquals(9, bebida.getStock());
    }

    @Test
    void registrarFechaYHoraActuales() {
        Bebida bebida = crearBebida();
        Venta venta = new Venta(crearSocio(), bebida);

        LocalDateTime antes = LocalDateTime.now();
        venta.registrar();
        LocalDateTime despues = LocalDateTime.now();

        assertFalse(venta.getFechaHora().isBefore(antes));
        assertFalse(venta.getFechaHora().isAfter(despues));
    }

    @Test
    void rechazarRegistroDuplicado() {
        Venta venta = new Venta(crearSocio(), crearBebida());

        venta.registrar();

        assertThrows(IllegalStateException.class,
                () -> venta.registrar());
    }

    @Test
    void noDescontarStockAlRechazarRegistroDuplicado() {
        Bebida bebida = crearBebida();
        Venta venta = new Venta(crearSocio(), bebida);

        venta.registrar();

        assertThrows(IllegalStateException.class,
                () -> venta.registrar());

        assertEquals(9, bebida.getStock());
    }
    @Test
    void rechazarVentaSinExistencias() {
        Bebida bebida = new Bebida("Energetica", 25.50, 0);
        Venta venta = new Venta(crearSocio(), bebida);

        assertThrows(IllegalStateException.class,
                () -> venta.registrar());

        assertNull(venta.getFechaHora());
        assertEquals(0, bebida.getStock());
    }

    // TOSTRING

    @Test
    void representarVentaPendienteComoTexto() {
        Venta venta = new Venta(crearSocio(), crearBebida());

        String resultado = venta.toString();

        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("Energetica"));
        assertTrue(resultado.contains("25.50"));
        assertTrue(resultado.contains("pendiente"));
    }

    @Test
    void representarVentaRegistradaComoTexto() {
        Venta venta = new Venta(crearSocio(), crearBebida());

        venta.registrar();

        String resultado = venta.toString();

        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("Energetica"));
        assertTrue(resultado.contains("25.50"));
        assertFalse(resultado.contains("pendiente"));
    }
}
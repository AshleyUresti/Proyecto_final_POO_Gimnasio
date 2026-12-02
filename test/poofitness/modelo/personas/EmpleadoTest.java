package poofitness.modelo.personas;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class EmpleadoTest {

    private static class EmpleadoPrueba extends Empleado {

        EmpleadoPrueba(int id, String nombre, String telefono, LocalDate fecha) {
            super(id, nombre, telefono, fecha);
        }

        @Override
        public String obtenerRol() {
            return "Empleado de prueba";
        }
    }

    @Test
    void debeCrearEmpleadoActivo() {
        EmpleadoPrueba empleado = new EmpleadoPrueba(
                1, "Carlos", "9211234567", LocalDate.now()
        );

        assertEquals(1, empleado.getIdEmpleado());
        assertTrue(empleado.isActivo());
    }

    @Test
    void debeRechazarIdentificadorCero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EmpleadoPrueba(
                        0, "Carlos", "9211234567", LocalDate.now()
                )
        );
    }

    @Test
    void debeRechazarIdentificadorNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EmpleadoPrueba(
                        -1, "Carlos", "9211234567", LocalDate.now()
                )
        );
    }

    @Test
    void debeDesactivarEmpleado() {
        EmpleadoPrueba empleado = new EmpleadoPrueba(
                1, "Carlos", "9211234567", LocalDate.now()
        );

        empleado.setActivo(false);

        assertFalse(empleado.isActivo());
    }

    @Test
    void debePermitirReactivarEmpleado() {
        EmpleadoPrueba empleado = new EmpleadoPrueba(
                1, "Carlos", "9211234567", LocalDate.now()
        );

        empleado.setActivo(false);
        empleado.setActivo(true);

        assertTrue(empleado.isActivo());
    }

    @Test
    void debeMostrarDatosEnToString() {
        EmpleadoPrueba empleado = new EmpleadoPrueba(
                1, "Carlos", "9211234567", LocalDate.of(2026, 1, 10)
        );

        assertTrue(empleado.toString().contains("Empleado de prueba #1"));
        assertTrue(empleado.toString().contains("activo=si"));
    }

    @Test
    void debeMostrarEstadoInactivoEnToString() {
        EmpleadoPrueba empleado = new EmpleadoPrueba(
                1, "Carlos", "9211234567", LocalDate.now()
        );

        empleado.setActivo(false);

        assertTrue(empleado.toString().contains("activo=no"));
    }
}
package poofitness.modelo.personas;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DueñoTest {

    private Dueño dueño;
    private Recepcionista recepcionista;

    @BeforeEach
    void setUp() {
        dueño = new Dueño(
                1, "Roberto", "9211234567", LocalDate.now()
        );

        recepcionista = new Recepcionista(
                10, "Laura", "9219876543", LocalDate.now(), "Matutino"
        );
    }

    @Test
    void debeCrearDuenoConDatosValidos() {
        assertEquals(1, dueño.getIdDueño());
        assertEquals("Dueño", dueño.obtenerRol());
    }

    @Test
    void debeRechazarIdentificadorCero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Dueño(0, "Roberto", "9211234567", LocalDate.now())
        );
    }

    @Test
    void debeRechazarIdentificadorNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Dueño(-1, "Roberto", "9211234567", LocalDate.now())
        );
    }

    @Test
    void debeIniciarSinEmpleados() {
        assertTrue(dueño.consultarEmpleados().isEmpty());
    }

    @Test
    void debeDarDeAltaEmpleado() {
        dueño.darDeAltaEmpleado(recepcionista);

        assertEquals(1, dueño.consultarEmpleados().size());
        assertTrue(dueño.consultarEmpleados().contains(recepcionista));
    }

    @Test
    void debeRechazarEmpleadoNuloAlDarDeAlta() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.darDeAltaEmpleado(null)
        );
    }

    @Test
    void debeRechazarEmpleadosConIdentificadorDuplicado() {
        dueño.darDeAltaEmpleado(recepcionista);

        Recepcionista duplicado = new Recepcionista(
                10, "María", "9211111111", LocalDate.now(), "Vespertino"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.darDeAltaEmpleado(duplicado)
        );
    }

    @Test
    void debeAsignarEmpleadoRegistradoYActivarlo() {
        dueño.darDeAltaEmpleado(recepcionista);
        recepcionista.setActivo(false);

        dueño.asignarEmpleado(recepcionista);

        assertTrue(recepcionista.isActivo());
    }

    @Test
    void debeRechazarEmpleadoNuloAlAsignar() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.asignarEmpleado(null)
        );
    }

    @Test
    void debeRechazarAsignacionDeEmpleadoNoRegistrado() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.asignarEmpleado(recepcionista)
        );
    }

    @Test
    void debeActualizarEmpleadoRegistrado() {
        dueño.darDeAltaEmpleado(recepcionista);

        Recepcionista actualizado = new Recepcionista(
                10, "Laura", "9210000000", LocalDate.now(), "Vespertino"
        );

        dueño.actualizarEmpleado(actualizado);

        assertEquals(actualizado, dueño.consultarEmpleados().get(0));
    }

    @Test
    void debeRechazarActualizacionDeEmpleadoNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.actualizarEmpleado(null)
        );
    }

    @Test
    void debeRechazarActualizacionDeEmpleadoNoRegistrado() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.actualizarEmpleado(recepcionista)
        );
    }

    @Test
    void debeDarDeBajaEmpleadoPorId() {
        dueño.darDeAltaEmpleado(recepcionista);

        dueño.darDeBajaEmpleado(10);

        assertTrue(dueño.consultarEmpleados().isEmpty());
    }

    @Test
    void debeDarDeBajaEmpleadoPorObjeto() {
        dueño.darDeAltaEmpleado(recepcionista);

        dueño.darDeBajaEmpleado(recepcionista);

        assertTrue(dueño.consultarEmpleados().isEmpty());
    }

    @Test
    void debeRechazarBajaDeEmpleadoInexistente() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.darDeBajaEmpleado(999)
        );
    }

    @Test
    void debeRechazarBajaDeEmpleadoNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> dueño.darDeBajaEmpleado((Empleado) null)
        );
    }

    @Test
    void debeDevolverCopiaDeLaListaDeEmpleados() {
        dueño.darDeAltaEmpleado(recepcionista);

        List<Empleado> empleados = dueño.consultarEmpleados();
        empleados.clear();

        assertEquals(1, dueño.consultarEmpleados().size());
    }

    @Test
    void debeMostrarCantidadDeEmpleadosEnToString() {
        dueño.darDeAltaEmpleado(recepcionista);

        assertTrue(dueño.toString().contains("empleados=1"));
    }

    @Test
    void darDeBajaEntrenadorDebeLiberarASusSocios() {
        Dueño dueño = new Dueño(1, "Pedro", "9211234567", LocalDate.now());
        Entrenador entrenador = new Entrenador(
                10, "Carlos", "9211234567", LocalDate.now(), "Fuerza"
        );
        Socio socio = new Socio(
                20, "Ana", "9211234567", LocalDate.now(), false
        );

        entrenador.agregarSocio(socio);
        dueño.darDeAltaEmpleado(entrenador);

        dueño.darDeBajaEmpleado(10);

        assertNull(socio.getEntrenador());
        assertTrue(entrenador.getSocios().isEmpty());
        assertTrue(dueño.consultarEmpleados().isEmpty());
    }
}
package poofitness.modelo.personas;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalDateTime;

import poofitness.modelo.acceso.ResultadoAcceso;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    private static class ClientePrueba extends Cliente {

        ClientePrueba(int id, String nombre, String telefono, LocalDate fecha) {
            super(id, nombre, telefono, fecha);
        }

        @Override
        public ResultadoAcceso verificarAcceso(LocalDateTime fechaHora) {
            return new ResultadoAcceso(
                    nombre, obtenerRol(), true, "Acceso de prueba"
            );
        }

        @Override
        public String obtenerRol() {
            return "Cliente de prueba";
        }
    }

    @Test
    void debeCrearClienteConDatosValidos() {
        ClientePrueba cliente = new ClientePrueba(
                1, "Ana", "9211234567", LocalDate.of(2026, 1, 10)
        );

        assertEquals(1, cliente.getIdCliente());
    }

    @Test
    void debeRechazarIdentificadorCero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ClientePrueba(
                        0, "Ana", "9211234567", LocalDate.now()
                )
        );
    }

    @Test
    void debeRechazarIdentificadorNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ClientePrueba(
                        -1, "Ana", "9211234567", LocalDate.now()
                )
        );
    }

    @Test
    void debeMostrarDatosEnToString() {
        ClientePrueba cliente = new ClientePrueba(
                1, "Ana", "9211234567", LocalDate.of(2026, 1, 10)
        );

        String resultado = cliente.toString();

        assertTrue(resultado.contains("Cliente de prueba #1"));
        assertTrue(resultado.contains("Ana"));
        assertTrue(resultado.contains("9211234567"));
    }

    @Test
    void debeVerificarAccesoMedianteImplementacionConcreta() {
        ClientePrueba cliente = new ClientePrueba(
                1, "Ana", "9211234567", LocalDate.now()
        );

        ResultadoAcceso resultado = cliente.verificarAcceso(LocalDateTime.now());

        assertTrue(resultado.isConcedido());
        assertEquals("Acceso de prueba", resultado.getMotivo());
    }
}
package poofitness.modelo.gestion;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import poofitness.modelo.acceso.HorarioAtencion;
import poofitness.modelo.acceso.ResultadoAcceso;
import poofitness.modelo.actividades.ClaseGrupal;
import poofitness.modelo.pagos.Visita;
import poofitness.modelo.personas.Cliente;
import poofitness.modelo.personas.Empleado;
import poofitness.modelo.personas.Socio;
import poofitness.modelo.personas.Visitante;
import poofitness.modelo.ventas.Bebida;
import poofitness.modelo.ventas.Venta;

/**
 * Clase que coordina a los demas componentes del sistema
 * (socios, visitas, acceso, clases y ventas)
 * Delega la logica de cada tema en su propia clase.
 */
public class Gimnasio {

    // ENCAPSULACION:
    private String nombre;
    private String ubicacion;

    private List<Socio> socios;
    private List<Visitante> visitantes;
    private List<Empleado> empleados;
    private List<ClaseGrupal> clases;
    private List<Bebida> bebidas;
    private List<Venta> ventas;

    private HorarioAtencion horario;

    public Gimnasio(String nombre, String ubicacion) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del gimnasio es obligatorio");
        }
        if (ubicacion == null || ubicacion.isBlank()) {
            throw new IllegalArgumentException("La ubicacion del gimnasio es obligatoria");
        }

        this.nombre = nombre;
        this.ubicacion = ubicacion;

        this.socios = new ArrayList<>();
        this.visitantes = new ArrayList<>();
        this.empleados = new ArrayList<>();
        this.clases = new ArrayList<>();
        this.bebidas = new ArrayList<>();
        this.ventas = new ArrayList<>();

        this.horario = new HorarioAtencion();
    }

    // ---------- Socios (RF-01, RF-02) ----------

    public void registrarSocio(Socio socio) {
        if (socio == null) {
            throw new IllegalArgumentException("El socio es obligatorio");
        }

        if (buscarSocio(socio.getIdCliente()) != null) {
            throw new IllegalArgumentException("Ya existe un socio con el ID " + socio.getIdCliente());
        }
        socios.add(socio);
    }

    /**
     * Busca un socio por id. Devuelve null si no existe.
     */
    public Socio consultarSocio(int id) {
        return buscarSocio(id);
    }

    public void actualizarSocio(Socio socio) {
        if (socio == null) {
            throw new IllegalArgumentException("El socio es obligatorio");
        }

        for (int i = 0; i < socios.size(); i++) {
            if (socios.get(i).getIdCliente() == socio.getIdCliente()) {
                socios.set(i, socio);
                return;
            }
        }
        throw new IllegalArgumentException("No existe un socio con el ID " + socio.getIdCliente());
    }

    public void darDeBajaSocio(int id) {
        Socio socio = buscarSocio(id);

        if (socio == null) {
            throw new IllegalArgumentException("No existe un socio con el ID " + id);
        }
        socios.remove(socio);
    }

    // ---------- Visitas (RF-04) ----------

    /**
     * Registra los datos del visitante (si es nuevo) y su visita (RN-03).
     */
    public Visitante registrarVisita(Visitante visitante, Visita visita) {
        if (visitante == null || visita == null) {
            throw new IllegalArgumentException("El visitante y la visita son obligatorios");
        }
        Visitante registrado = buscarVisitante(visitante.getIdCliente());

        if (registrado == null) {
            visitante.registrarVisita(visita);
            visitantes.add(visitante);
            return visitante;
        }
        registrado.registrarVisita(visita);
        return registrado;
    }

    /**
     * Busca un visitante por id. Devuelve null si no existe.
     */
    public Visitante consultarVisitante(int id) {
        return buscarVisitante(id);
    }

    // ---------- Acceso (RF-05) ----------

    /**
     * Verifica si el cliente puede ingresar al gimnasio
     * Primero comprueba el horario de atencion y despues
     * delega la validacion de acceso al tipo de cliente
     * Nota: no se manejan dias festivos actualmente
     */
    public ResultadoAcceso verificarAcceso(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }

        LocalDateTime ahora = LocalDateTime.now();

        if (!horario.estaAbierto(ahora, false)) {
            return new ResultadoAcceso(
                cliente.getNombre(),
                cliente.obtenerRol(),
                false,
                "El gimnasio esta cerrado en este horario");
        }
        return cliente.verificarAcceso(ahora);
    }

    // ---------- Clases grupales (RF-07) ----------

    public void crearClase(ClaseGrupal clase) {
        if (clase == null) {
            throw new IllegalArgumentException("La clase es obligatoria");
        }

        if (buscarClase(clase.getIdClase()) != null) {
            throw new IllegalArgumentException("Ya existe una clase con el id " + clase.getIdClase());
        }
        clases.add(clase);
    }

    /**
     * Busca una clase por id. Devuelve null si no existe.
     */
    public ClaseGrupal consultarClase(int id) {
        return buscarClase(id);
    }

    /**
     * Devuelve una copia de la lista de clases.
     */
    public List<ClaseGrupal> consultarClases() {
        return new ArrayList<>(clases);
    }

    public void cancelarClase(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException ("El ID de la clase es invalido");
        }

        ClaseGrupal clase = buscarClase(id);
        if (clase == null) {
            throw new IllegalArgumentException("No existe una clase con el id " + id);
        }
        clase.cancelar();
    }

    /**
     * Consulta las clases grupales programadas o registradas
     */
    public String consultarHorarioClases() {
        String horario = "======== HORARIO CLASES GRUPALES ========\n";

        if (clases.isEmpty()) {
            return horario + "No hay clases grupales programadas\n";
        }

        for (ClaseGrupal clase : clases) {
            horario += clase + "\n";
            horario += "=========================================\n";
        }

        return horario;
    }

    // ---------- Bebidas y ventas (RF-09) ----------

    public void registrarBebida(Bebida bebida) {
        if (bebida == null) {
            throw new IllegalArgumentException("La bebida es obligatoria");
        }

        for (Bebida b : bebidas) {
            if (b.getNombre().equalsIgnoreCase(bebida.getNombre())) {
                throw new IllegalArgumentException(
                    "Ya existe la bebida " + bebida.getNombre() +
                    ", use reabastecer para agregar existencias");
            }
        }
        bebidas.add(bebida);
    }

    /**
     * Vende una bebida registrada a un cliente. Si no hay existencias, la venta no se registra (RN-08).
     */
    public Venta venderBebida(Cliente cliente, Bebida bebida) {
        if (cliente == null || bebida == null) {
            throw new IllegalArgumentException("El cliente y la bebida son obligatorios");
        }

        if (!bebidas.contains(bebida)) {
            throw new IllegalArgumentException("La bebida no esta registrada en el gimnasio");
        }

        Venta venta = new Venta(cliente, bebida);
        venta.registrar();
        ventas.add(venta);

        return venta;
    }

    /**
     * Devuelve una copia de la lista de bebidas con sus existencias.
     */
    public List<Bebida> consultarStock() {
        return new ArrayList<>(bebidas);
    }

    // ---------- Horario (RF-11) ----------

    public String consultarHorario() {
        return horario.consultarHorario();
    }

    // ---------- Busquedas internas ----------

    private Socio buscarSocio(int id) {
        for (Socio socio : socios) {
            if (socio.getIdCliente() == id) {
                return socio;
            }
        }
        return null;
    }

    private Visitante buscarVisitante(int id) {
        for (Visitante visitante : visitantes) {
            if (visitante.getIdCliente() == id) {
                return visitante;
            }
        }
        return null;
    }

    private ClaseGrupal buscarClase(int id) {
        for (ClaseGrupal clase : clases) {
            if (clase.getIdClase() == id) {
                return clase;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return nombre + " (" + ubicacion + ")";
    }
}

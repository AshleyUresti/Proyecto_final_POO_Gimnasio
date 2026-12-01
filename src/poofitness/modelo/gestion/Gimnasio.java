package poofitness.modelo.gestion;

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

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que coordina a los demas componentes del sistema (socios, visitas, acceso,
 * clases y ventas). Delega la logica de cada tema en su propia clase.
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
            throw new IllegalArgumentException("Ya existe un socio con el id " + socio.getIdCliente());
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
        throw new IllegalArgumentException("No existe un socio con el id " + socio.getIdCliente());
    }

    public void darDeBajaSocio(int id) {
        Socio socio = buscarSocio(id);
        if (socio == null) {
            throw new IllegalArgumentException("No existe un socio con el id " + id);
        }
        socios.remove(socio);
    }

    // ---------- Visitas (RF-04) ----------

    /**
     * Registra los datos del visitante (si es nuevo) y su visita (RN-03).
     */
    public void registrarVisita(Visitante visitante, Visita visita) {
        if (visitante == null || visita == null) {
            throw new IllegalArgumentException("El visitante y la visita son obligatorios");
        }
        Visitante registrado = buscarVisitante(visitante.getIdCliente());
        if (registrado == null) {
            visitantes.add(visitante);
            registrado = visitante;
        }
        registrado.registrarVisita(visita);
    }

    /**
     * Busca un visitante por id. Devuelve null si no existe.
     */
    public Visitante consultarVisitante(int id) {
        return buscarVisitante(id);
    }

    // ---------- Acceso (RF-05) ----------

    /**
     * Verifica si el cliente puede entrar ahora: primero el horario de atencion y luego
     * la membresia (socio) o la visita pagada (visitante), segun el tipo de cliente.
     * Polimorfismo: cada tipo de cliente resuelve su propia verificacion.
     * Nota: no se manejan dias festivos (se toma esFestivo = false).
     */
    public ResultadoAcceso verificarAcceso(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }
        LocalDateTime ahora = LocalDateTime.now();
        if (!horario.estaAbierto(ahora, false)) {
            return new ResultadoAcceso(cliente.getNombre(), cliente.obtenerRol(), false,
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
        ClaseGrupal clase = buscarClase(id);
        if (clase == null) {
            throw new IllegalArgumentException("No existe una clase con el id " + id);
        }
        clase.cancelar();
    }

    // ---------- Bebidas y ventas (RF-09) ----------

    public void registrarBebida(Bebida bebida) {
        if (bebida == null) {
            throw new IllegalArgumentException("La bebida es obligatoria");
        }
        for (Bebida b : bebidas) {
            if (b.getNombre().equalsIgnoreCase(bebida.getNombre())) {
                throw new IllegalArgumentException("Ya existe la bebida " + bebida.getNombre()
                        + ", use reabastecer para agregar existencias");
            }
        }
        bebidas.add(bebida);
    }

    /**
     * Vende una bebida registrada a un cliente. Si no hay existencias, la venta no se registra (RN-08).
     */
    public Venta venderBebida(Cliente cliente, Bebida bebida) {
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
        for (Socio s : socios) {
            if (s.getIdCliente() == id) {
                return s;
            }
        }
        return null;
    }

    private Visitante buscarVisitante(int id) {
        for (Visitante v : visitantes) {
            if (v.getIdCliente() == id) {
                return v;
            }
        }
        return null;
    }

    private ClaseGrupal buscarClase(int id) {
        for (ClaseGrupal c : clases) {
            if (c.getIdClase() == id) {
                return c;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return nombre + " (" + ubicacion + ")";
    }
}

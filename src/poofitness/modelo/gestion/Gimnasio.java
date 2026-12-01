package poofitness.modelo.gestion;

import java.util.ArrayList;
import java.util.List;
import poofitness.modelo.actividades.ClaseGrupal;

public class Gimnasio {
    private String nombre;
    private String ubicacion;
    
    /* Pendiente por dependencia
    private List<Socio> socios;
    private List<Visitante> visitantes;
    private List<Empleado> empleados;
    */

    private List<ClaseGrupal> clases;

    /* Pendiente por dependencia
    private List<Bebida> bebidas;
    private List<Venta> venta;
    */

    public Gimnasio(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.clases = new ArrayList<>();
    }

    /* Pendiente por dependencia
    public void registrarSocio(Socio socio)
    public Socio consultarSocio(int id)
    public void actualizarSocio(Socio socio)
    public void darDeBajaSocio(int id)
    public void registrarVisitante(Visitante visitante, Visita visita)
    public ResultadoAcceso verificarAcceso(Cliente cliente)
    */

    public void crearClase(ClaseGrupal clase) {
        if (clase == null) {
            throw new IllegalArgumentException("La nueva clase no puede ser nula");
        }
        clases.add(clase);
    }

    public void cancelarClase(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID de la clase es invalido");
        }
        for (ClaseGrupal clase : clases) {
            if (clase.getIdClase() == id) {
                clase.cancelar();
                return;
            }
        }
        throw new IllegalArgumentException("No se encontró una clase con el ID #" + id);
    }

    /* Pendiente por dependencia
    public void registrarBebida(Bebida bebida)
    public Venta venderBebida(Cliente cliente, Bebida bebida)
    public List<Bebida> consultarStock()
    */

    public String consultarHorario() {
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
}
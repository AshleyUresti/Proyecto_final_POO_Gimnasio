package poofitness.app;

import poofitness.modelo.acceso.ResultadoAcceso;
import poofitness.modelo.actividades.ClaseGrupal;
import poofitness.modelo.actividades.PlanEjercicios;
import poofitness.modelo.actividades.TipoClase;
import poofitness.modelo.gestion.Gimnasio;
import poofitness.modelo.membresias.Membresia;
import poofitness.modelo.membresias.MembresiaAnual;
import poofitness.modelo.membresias.MembresiaMensual;
import poofitness.modelo.membresias.MembresiaSemanal;
import poofitness.modelo.pagos.Pago;
import poofitness.modelo.pagos.Visita;
import poofitness.modelo.personas.Cliente;
import poofitness.modelo.personas.Dueño;
import poofitness.modelo.personas.Empleado;
import poofitness.modelo.personas.Entrenador;
import poofitness.modelo.personas.Recepcionista;
import poofitness.modelo.personas.Socio;
import poofitness.modelo.personas.Visitante;
import poofitness.modelo.promociones.DescuentoEstudiante;
import poofitness.modelo.ventas.Bebida;
import poofitness.modelo.ventas.Venta;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Interfaz de consola del sistema. Solo pide datos y muestra resultados:
 * toda la logica de negocio vive en las clases del modelo.
 */
public class MenuConsola {

    private static final double COSTO_VISITA = 80.0;
    private static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Gimnasio gimnasio;
    private Dueño dueño;
    private Scanner entrada;

    private int siguienteIdCliente = 1;
    private int siguienteIdEmpleado = 1;

    public MenuConsola(Gimnasio gimnasio, Dueño dueño) {
        this.gimnasio = gimnasio;
        this.dueño = dueño;
        this.entrada = new Scanner(System.in);
    }

    // =====================================================================
    // Menu principal
    // =====================================================================

    public void iniciar() {
        System.out.println("=== " + gimnasio + " ===");
        try {
            submenu("MENU PRINCIPAL", "Salir",
                    new String[]{"Socios", "Membresias", "Visitas", "Control de acceso",
                        "Clases grupales", "Entrenamiento personalizado", "Bebidas y ventas",
                        "Horario de atencion", "Administracion de personal (dueño)"},
                    this::menuSocios, this::menuMembresias, this::menuVisitas, this::controlAcceso,
                    this::menuClases, this::menuEntrenamiento, this::menuBebidas,
                    this::mostrarHorario, this::menuPersonal);
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada finalizada.");
        }
        System.out.println("Hasta luego.");
    }

    /**
     * Muestra un menu numerado y ejecuta la accion elegida hasta que se elige la opcion 0.
     */
    private void submenu(String titulo, String textoSalida, String[] opciones, Runnable... acciones) {
        int opcion;
        do {
            System.out.println("\n--- " + titulo + " ---");
            for (int i = 0; i < opciones.length; i++) {
                System.out.println((i + 1) + ". " + opciones[i]);
            }
            System.out.println("0. " + textoSalida);
            opcion = leerEntero("Opcion: ");
            if (opcion >= 1 && opcion <= acciones.length) {
                ejecutar(acciones[opcion - 1]);
            } else if (opcion != 0) {
                System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    /**
     * Ejecuta una accion y muestra el mensaje de error si el modelo rechaza la operacion.
     */
    private void ejecutar(Runnable accion) {
        try {
            accion.run();
        } catch (NoSuchElementException e) {
            throw e;
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // =====================================================================
    // Socios (RF-01, RF-02)
    // =====================================================================

    private void menuSocios() {
        submenu("SOCIOS", "Volver",
                new String[]{"Registrar socio", "Consultar socio", "Actualizar socio", "Dar de baja socio"},
                this::registrarSocio, this::consultarSocio, this::actualizarSocio, this::darDeBajaSocio);
    }

    private void registrarSocio() {
        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Telefono: ");
        boolean estudiante = leerSiNo("Es estudiante? (s/n): ");
        Socio socio = new Socio(siguienteIdCliente++, nombre, telefono, LocalDate.now(), estudiante);
        gimnasio.registrarSocio(socio);
        System.out.println("Socio registrado: " + socio);
        if (leerSiNo("Contratar membresia ahora? (s/n): ")) {
            contratarMembresiaA(socio);
        }
    }

    private void consultarSocio() {
        Socio socio = pedirSocio();
        System.out.println(socio);
        System.out.println("Membresia vigente: " + (socio.tieneMembresiaVigente() ? "si" : "no"));
    }

    private void actualizarSocio() {
        Socio socio = pedirSocio();
        System.out.println("Datos actuales: " + socio);
        socio.setTelefono(leerTexto("Nuevo telefono: "));
        if (socio.esEstudiante()) {
            socio.setCredencialVigente(leerSiNo("Tiene credencial de estudiante vigente? (s/n): "));
        }
        gimnasio.actualizarSocio(socio);
        System.out.println("Socio actualizado: " + socio);
    }

    private void darDeBajaSocio() {
        Socio socio = pedirSocio();
        if (leerSiNo("Dar de baja a " + socio.getNombre() + "? (s/n): ")) {
            gimnasio.darDeBajaSocio(socio.getIdCliente());
            System.out.println("Socio dado de baja.");
        }
    }

    // =====================================================================
    // Membresias y promocion (RF-03, RF-10)
    // =====================================================================

    private void menuMembresias() {
        submenu("MEMBRESIAS", "Volver",
                new String[]{"Contratar membresia", "Consultar vigencia", "Renovar membresia"},
                () -> contratarMembresiaA(pedirSocio()), this::consultarVigencia, this::renovarMembresia);
    }

    private void contratarMembresiaA(Socio socio) {
        if (socio.tieneMembresiaVigente()) {
            throw new IllegalStateException(
                    "El socio ya tiene una membresia vigente (RN-04). Use la opcion de renovar.");
        }
        Membresia membresia = pedirMembresia();
        double precio = precioConPromocion(socio, membresia);
        if (!confirmarCobro(precio)) {
            return;
        }
        socio.contratarMembresia(membresia);
        membresia.registrarPago();
        System.out.println(new Pago(precio, "Membresia " + membresia.getTipo()));
        System.out.println("Membresia contratada: " + membresia);
        System.out.println("Beneficios: " + membresia.getBeneficios());
    }

    private void consultarVigencia() {
        Socio socio = pedirSocio();
        Membresia membresia = socio.getMembresia();
        if (membresia == null) {
            System.out.println("El socio no tiene membresia.");
            return;
        }
        System.out.println(membresia);
        System.out.println("Vigente hoy: " + (socio.tieneMembresiaVigente() ? "si" : "no"));
    }

    private void renovarMembresia() {
        Socio socio = pedirSocio();
        Membresia actual = socio.getMembresia();
        if (actual == null) {
            throw new IllegalStateException("El socio no tiene membresia. Use la opcion de contratar.");
        }
        double precio = precioConPromocion(socio, actual);
        if (!confirmarCobro(precio)) {
            return;
        }
        socio.renovarMembresia();
        socio.getMembresia().registrarPago();
        System.out.println(new Pago(precio, "Renovacion membresia " + actual.getTipo()));
        System.out.println("Membresia renovada: " + socio.getMembresia());
    }

    /**
     * Muestra el precio de la membresia. Si el socio es estudiante y presenta credencial vigente,
     * muestra el precio original y el precio con descuento (RN-10). Devuelve el precio a cobrar.
     */
    private double precioConPromocion(Socio socio, Membresia membresia) {
        double original = membresia.calcularPrecio();
        if (socio.esEstudiante()) {
            socio.setCredencialVigente(leerSiNo("El socio es estudiante. Presenta credencial vigente? (s/n): "));
            DescuentoEstudiante promocion = new DescuentoEstudiante();
            if (promocion.esAplicable(socio)) {
                double conDescuento = membresia.calcularPrecioFinal(promocion);
                System.out.println("Precio original: $" + dinero(original));
                System.out.println("Precio con descuento de " + (int) promocion.getPorcentaje() + "%: $"
                        + dinero(conDescuento));
                return conDescuento;
            }
        }
        System.out.println("Precio: $" + dinero(original));
        return original;
    }

    private Membresia pedirMembresia() {
        System.out.println("Tipo de membresia: 1. Semanal  2. Mensual  3. Anual");
        int tipo = leerEntero("Tipo: ");
        LocalDate hoy = LocalDate.now();
        switch (tipo) {
            case 1 -> {
                return new MembresiaSemanal(hoy);
            }
            case 2 -> {
                return new MembresiaMensual(hoy);
            }
            case 3 -> {
                return new MembresiaAnual(hoy);
            }
            default -> throw new IllegalArgumentException("Tipo de membresia no valido");
        }
    }

    // =====================================================================
    // Visitas (RF-01, RF-04)
    // =====================================================================

    private void menuVisitas() {
        submenu("VISITAS", "Volver",
                new String[]{"Registrar visita (con pago)", "Consultar visitas de un visitante"},
                this::registrarVisita, this::consultarVisitas);
    }

    private void registrarVisita() {
        Visitante visitante;

        if (leerSiNo("Es un visitante nuevo? (s/n): ")) {
            String nombre = leerTexto("Nombre: ");
            String telefono = leerTexto("Telefono: ");
            visitante = new Visitante(
                siguienteIdCliente++,
                nombre,
                telefono,
                LocalDate.now()
            );
        } else {
            visitante = pedirVisitante();
        }

        if (!confirmarCobro(COSTO_VISITA)) {
            return;
        }

        Visita visita = new Visita(LocalDate.now(), COSTO_VISITA);
        visita.registrarPago(
            new Pago(COSTO_VISITA, "Visita de un dia")
        );

        // Gimnasio devuelve el visitante que realmente recibió la visita.
        Visitante registrado = gimnasio.registrarVisita(visitante, visita);

        System.out.println("Visita registrada: " + visita);
        System.out.println("Visitante: " + registrado);
    }

    private void consultarVisitas() {
        Visitante visitante = pedirVisitante();
        List<Visita> visitas = visitante.getVisitas();
        if (visitas.isEmpty()) {
            System.out.println("El visitante no tiene visitas registradas.");
        }
        for (Visita v : visitas) {
            System.out.println(v);
        }
    }

    // =====================================================================
    // Control de acceso (RF-05)
    // =====================================================================

    private void controlAcceso() {
        Cliente cliente = pedirCliente();
        ResultadoAcceso resultado = gimnasio.verificarAcceso(cliente);
        System.out.println(resultado);
    }

    // =====================================================================
    // Clases grupales (RF-07)
    // =====================================================================

    private void menuClases() {
        submenu("CLASES GRUPALES", "Volver",
                new String[]{"Crear clase", "Consultar clases", "Modificar horario", "Asignar entrenador",
                    "Inscribir socio", "Cancelar clase"},
                this::crearClase, this::consultarClases, this::modificarHorarioClase,
                this::asignarEntrenadorAClase, this::inscribirSocioEnClase, this::cancelarClase);
    }

    private void crearClase() {
        System.out.println("Tipo de clase: 1. Yoga  2. Zumba");
        int tipo = leerEntero("Tipo: ");
        if (tipo < 1 || tipo > TipoClase.values().length) {
            throw new IllegalArgumentException("Tipo de clase no valido");
        }
        LocalDateTime inicio = leerFechaHora("Inicio (yyyy-MM-dd HH:mm): ");
        LocalDateTime fin = leerFechaHora("Fin (yyyy-MM-dd HH:mm): ");
        ClaseGrupal clase = new ClaseGrupal(TipoClase.values()[tipo - 1], inicio, fin);
        if (leerSiNo("Asignar entrenador ahora? (s/n): ")) {
            clase.asignarEntrenador(pedirEntrenador());
        }
        gimnasio.crearClase(clase);
        System.out.println("Clase creada: " + clase);
    }

    private void consultarClases() {
        List<ClaseGrupal> clases = gimnasio.consultarClases();
        if (clases.isEmpty()) {
            System.out.println("No hay clases registradas.");
        }
        for (ClaseGrupal c : clases) {
            System.out.println(c);
        }
    }

    private void modificarHorarioClase() {
        ClaseGrupal clase = pedirClase();
        LocalDateTime inicio = leerFechaHora("Nuevo inicio (yyyy-MM-dd HH:mm): ");
        LocalDateTime fin = leerFechaHora("Nuevo fin (yyyy-MM-dd HH:mm): ");
        clase.modificarHorario(inicio, fin);
        System.out.println("Horario modificado: " + clase);
    }

    private void asignarEntrenadorAClase() {
        ClaseGrupal clase = pedirClase();
        clase.asignarEntrenador(pedirEntrenador());
        System.out.println("Entrenador asignado: " + clase);
    }

    private void inscribirSocioEnClase() {
        ClaseGrupal clase = pedirClase();
        clase.inscribirSocio(pedirSocio());
        System.out.println("Socio inscrito: " + clase);
    }

    private void cancelarClase() {
        ClaseGrupal clase = pedirClase();
        if (leerSiNo("Cancelar la clase " + clase.getIdClase() + "? (s/n): ")) {
            gimnasio.cancelarClase(clase.getIdClase());
            System.out.println("Clase cancelada.");
        }
    }

    // =====================================================================
    // Entrenamiento personalizado (RF-08)
    // =====================================================================

    private void menuEntrenamiento() {
        submenu("ENTRENAMIENTO PERSONALIZADO", "Volver",
                new String[]{"Asignar entrenador a un socio", "Crear plan de ejercicios",
                    "Agregar ejercicio al plan", "Actualizar objetivo del plan", "Consultar plan"},
                this::asignarEntrenadorASocio, this::crearPlan, this::agregarEjercicio,
                this::actualizarObjetivoPlan, this::consultarPlan);
    }

    private void asignarEntrenadorASocio() {
        Socio socio = pedirSocio();
        Entrenador entrenador = pedirEntrenador();
        socio.asignarEntrenador(entrenador);
        System.out.println(entrenador.getNombre() + " es ahora el entrenador de " + socio.getNombre() + ".");
    }

    private void crearPlan() {
        Socio socio = pedirSocio();
        if (socio.getPlan() != null) {
            throw new IllegalStateException("El socio ya tiene un plan. Agregue ejercicios o actualice el objetivo.");
        }
        socio.setPlan(new PlanEjercicios(leerTexto("Objetivo del plan: ")));
        System.out.println("Plan creado: " + socio.getPlan());
    }

    private void agregarEjercicio() {
        PlanEjercicios plan = pedirPlan(pedirSocio());
        plan.agregarEjercicio(leerTexto("Ejercicio: "));
        System.out.println("Plan: " + plan);
    }

    private void actualizarObjetivoPlan() {
        PlanEjercicios plan = pedirPlan(pedirSocio());
        plan.actualizarObjetivo(leerTexto("Nuevo objetivo: "));
        System.out.println("Plan: " + plan);
    }

    private void consultarPlan() {
        System.out.println(pedirPlan(pedirSocio()));
    }

    private PlanEjercicios pedirPlan(Socio socio) {
        PlanEjercicios plan = socio.getPlan();
        if (plan == null) {
            throw new IllegalStateException("El socio no tiene plan de ejercicios.");
        }
        return plan;
    }

    // =====================================================================
    // Bebidas y ventas (RF-09)
    // =====================================================================

    private void menuBebidas() {
        submenu("BEBIDAS Y VENTAS", "Volver",
                new String[]{"Registrar bebida", "Reabastecer bebida", "Vender bebida", "Consultar stock"},
                this::registrarBebida, this::reabastecerBebida, this::venderBebida, this::consultarStock);
    }

    private void registrarBebida() {
        String nombre = leerTexto("Nombre de la bebida: ");
        double precio = leerDecimal("Precio: ");
        int stock = leerEntero("Existencias iniciales: ");
        gimnasio.registrarBebida(new Bebida(nombre, precio, stock));
        System.out.println("Bebida registrada.");
    }

    private void reabastecerBebida() {
        Bebida bebida = pedirBebida();
        bebida.reabastecer(leerEntero("Cantidad a agregar: "));
        System.out.println("Stock actualizado: " + bebida);
    }

    private void venderBebida() {
        Cliente cliente = pedirCliente();
        Bebida bebida = pedirBebida();
        if (!bebida.hayExistencias()) {
            throw new IllegalStateException("No hay existencias de " + bebida.getNombre());
        }
        if (!confirmarCobro(bebida.getPrecio())) {
            return;
        }
        Venta venta = gimnasio.venderBebida(cliente, bebida);
        System.out.println("Venta registrada: " + venta);
    }

    private void consultarStock() {
        List<Bebida> stock = gimnasio.consultarStock();
        if (stock.isEmpty()) {
            System.out.println("No hay bebidas registradas.");
        }
        for (Bebida b : stock) {
            System.out.println(b);
        }
    }

    // =====================================================================
    // Horario (RF-11)
    // =====================================================================

    private void mostrarHorario() {
        System.out.println(gimnasio.consultarHorario());
    }

    // =====================================================================
    // Administracion de personal (RF-06, RN-09: solo el dueño)
    // =====================================================================

    private void menuPersonal() {
        submenu("ADMINISTRACION DE PERSONAL", "Volver",
                new String[]{"Dar de alta empleado", "Consultar personal", "Actualizar empleado",
                    "Dar de baja empleado"},
                this::altaEmpleado, this::consultarPersonal, this::actualizarEmpleado, this::bajaEmpleado);
    }

    private void altaEmpleado() {
        System.out.println("Tipo de empleado: 1. Recepcionista  2. Entrenador");
        int tipo = leerEntero("Tipo: ");
        if (tipo != 1 && tipo != 2) {
            throw new IllegalArgumentException("Tipo de empleado no valido");
        }
        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Telefono: ");
        Empleado empleado;
        if (tipo == 1) {
            String turno = leerTexto("Turno (por ejemplo, matutino o vespertino): ");
            empleado = new Recepcionista(siguienteIdEmpleado++, nombre, telefono, LocalDate.now(), turno);
        } else {
            String especialidad = leerTexto("Especialidad: ");
            empleado = new Entrenador(siguienteIdEmpleado++, nombre, telefono, LocalDate.now(), especialidad);
        }
        dueño.darDeAltaEmpleado(empleado);
        System.out.println("Empleado dado de alta: " + empleado);
    }

    private void consultarPersonal() {
        List<Empleado> personal = dueño.consultarEmpleados();
        if (personal.isEmpty()) {
            System.out.println("No hay personal registrado.");
        }
        for (Empleado e : personal) {
            System.out.println(e);
        }
    }

    private void actualizarEmpleado() {
        Empleado empleado = pedirEmpleado();
        System.out.println("Datos actuales: " + empleado);
        empleado.setTelefono(leerTexto("Nuevo telefono: "));
        if (empleado instanceof Recepcionista) {
            ((Recepcionista) empleado).setTurno(leerTexto("Nuevo turno: "));
        }
        empleado.setActivo(leerSiNo("Esta activo? (s/n): "));
        dueño.actualizarEmpleado(empleado);
        System.out.println("Empleado actualizado: " + empleado);
    }

    private void bajaEmpleado() {
        Empleado empleado = pedirEmpleado();
        if (leerSiNo("Dar de baja a " + empleado.getNombre() + "? (s/n): ")) {
            dueño.darDeBajaEmpleado(empleado.getIdEmpleado());
            System.out.println("Empleado dado de baja.");
        }
    }

    // =====================================================================
    // Busquedas que piden un id al usuario
    // =====================================================================

    private Socio pedirSocio() {
        int id = leerEntero("Id del socio: ");
        Socio socio = gimnasio.consultarSocio(id);
        if (socio == null) {
            throw new IllegalArgumentException("No existe un socio con el id " + id);
        }
        return socio;
    }

    private Visitante pedirVisitante() {
        int id = leerEntero("Id del visitante: ");
        Visitante visitante = gimnasio.consultarVisitante(id);
        if (visitante == null) {
            throw new IllegalArgumentException("No existe un visitante con el id " + id);
        }
        return visitante;
    }

    private Cliente pedirCliente() {
        System.out.println("Tipo de cliente: 1. Socio  2. Visitante");
        int tipo = leerEntero("Tipo: ");
        if (tipo == 1) {
            return pedirSocio();
        }
        if (tipo == 2) {
            return pedirVisitante();
        }
        throw new IllegalArgumentException("Tipo de cliente no valido");
    }

    private ClaseGrupal pedirClase() {
        int id = leerEntero("Id de la clase: ");
        ClaseGrupal clase = gimnasio.consultarClase(id);
        if (clase == null) {
            throw new IllegalArgumentException("No existe una clase con el id " + id);
        }
        return clase;
    }

    private Empleado pedirEmpleado() {
        int id = leerEntero("Id del empleado: ");
        for (Empleado e : dueño.consultarEmpleados()) {
            if (e.getIdEmpleado() == id) {
                return e;
            }
        }
        throw new IllegalArgumentException("No existe un empleado con el id " + id);
    }

    private Entrenador pedirEntrenador() {
        List<Entrenador> entrenadores = new ArrayList<>();
        for (Empleado e : dueño.consultarEmpleados()) {
            if (e instanceof Entrenador) {
                entrenadores.add((Entrenador) e);
            }
        }
        if (entrenadores.isEmpty()) {
            throw new IllegalStateException("No hay entrenadores registrados. El dueño debe darlos de alta.");
        }
        System.out.println("Entrenadores:");
        for (Entrenador e : entrenadores) {
            System.out.println("  " + e.getIdEmpleado() + ". " + e.getNombre() + " (" + e.getEspecialidad() + ")");
        }
        int id = leerEntero("Id del entrenador: ");
        for (Entrenador e : entrenadores) {
            if (e.getIdEmpleado() == id) {
                return e;
            }
        }
        throw new IllegalArgumentException("No existe un entrenador con el id " + id);
    }

    private Bebida pedirBebida() {
        List<Bebida> stock = gimnasio.consultarStock();
        if (stock.isEmpty()) {
            throw new IllegalStateException("No hay bebidas registradas.");
        }
        for (int i = 0; i < stock.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + stock.get(i));
        }
        int numero = leerEntero("Numero de bebida: ");
        if (numero < 1 || numero > stock.size()) {
            throw new IllegalArgumentException("Numero de bebida no valido");
        }
        return stock.get(numero - 1);
    }

    // =====================================================================
    // Lectura de datos
    // =====================================================================

    private boolean confirmarCobro(double monto) {
        boolean confirmado = leerSiNo("Confirmar cobro de $" + dinero(monto) + "? (s/n): ");
        if (!confirmado) {
            System.out.println("Operacion cancelada.");
        }
        return confirmado;
    }

    private String dinero(double monto) {
        return String.format("%.2f", monto);
    }

    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El dato no puede estar vacio.");
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }

    private boolean leerSiNo(String mensaje) {
        while (true) {
            String respuesta = leerTexto(mensaje).toLowerCase();
            if (respuesta.equals("s") || respuesta.equals("si")) {
                return true;
            }
            if (respuesta.equals("n") || respuesta.equals("no")) {
                return false;
            }
            System.out.println("Responda s o n.");
        }
    }

    private LocalDateTime leerFechaHora(String mensaje) {
        while (true) {
            try {
                return LocalDateTime.parse(leerTexto(mensaje), FORMATO_FECHA_HORA);
            } catch (DateTimeParseException e) {
                System.out.println("Formato no valido. Ejemplo: 2026-12-05 18:00");
            }
        }
    }
}

# POO Fitness — Sistema de Gestión para Gimnasio 

> **Asignatura:** Diseño y Programación Orientada a Objetos  
> **Estado:** Finalizado  
> **Dominio:** Gimnasio *"POO Fitness"* (Coatzacoalcos, Veracruz)

---

## 1. Investigación y Reglas del Negocio

### 1.1 Descripción del Dominio

**POO Fitness** es un establecimiento deportivo ubicado en Coatzacoalcos con una sola sucursal. Ofrece a sus socios acceso a áreas de entrenamiento (zona de pesas y cardio), clases grupales (**yoga** y **zumba**) y planes de entrenamiento personalizado.

#### Horario de Atención
* **Entre semana:** 07:00 a 22:00 hrs.
* **Fines de semana y días festivos:** 08:00 a 15:00 hrs.

#### Procesos Principales
1. **Registro de socios:** inscripción de una persona, registro de sus datos y asignación de una membresía.
2. **Gestión de membresías:** contratación, pago, renovación o vencimiento según su duración (**semanal**, **mensual** o **anual**).
3. **Gestión de visitas:** pago de acceso diario y registro de datos del visitante.
4. **Gestión de ventas:** cobro y registro de bebidas energéticas vendidas a un socio o visitante.
5. **Control de acceso:** verificación de membresía vigente (socio) o visita pagada en el día (visitante), mostrando identidad y autorización de ingreso.
6. **Gestión de clases grupales:** programación de clases con horario e instructor, e inscripción de socios.
7. **Entrenamiento personalizado:** asignación de un entrenador a un socio y seguimiento a su plan de ejercicios.
8. **Administración del personal:** alta y asignación de entrenadores y recepcionistas.
9. **Gestión de promociones:** aplicación de descuento del **25%** en la membresía seleccionada si el socio presenta credencial de estudiante vigente.

#### Alcance del Sistema
* **Incluido:** socios, membresías, visitas, horario de atención, venta de bebidas energéticas y su *stock*, pagos, promociones, entrenamiento personalizado, clases grupales, entrenadores, recepcionistas y dueño.
* **Excluido:** nómina y control de equipo o mantenimiento.

---

### 1.2 Roles

#### Visitantes y Socios
* **Visitante:** accede por un día previo pago de visita, registra sus datos con el recepcionista y puede comprar bebidas.
* **Socio:** accede según su membresía vigente, asiste a clases grupales, puede tener un entrenador personalizado y compra bebidas. Si es estudiante con credencial vigente, puede obtener descuento en su membresía.

#### Personal
* **Recepcionista:** atiende la entrada; registra socios y visitantes; cobra membresías, visitas y ventas; controla el acceso; verifica credencial de estudiante y aplica el descuento; e informa el horario de atención. Es el usuario principal del sistema.
* **Entrenador:** da seguimiento al plan de ejercicios de los socios asignados y puede impartir clases grupales (yoga, zumba).
* **Dueño:** administra al personal mediante el alta y asignación de entrenadores y recepcionistas.

---

### 1.3 Reglas de Negocio

#### Acceso y Membresías
* **RN-01:** Un socio solo puede entrar al gimnasio si su membresía está vigente.
* **RN-02:** Existen distintos tipos de membresía (semanal, mensual y anual), cada una con precio y beneficios distintos.
* **RN-03:** El visitante solo puede acceder el día en que pagó su visita, y sus datos deben registrarse antes de entrar.
* **RN-04:** Un socio solo puede tener una membresía vigente a la vez.

#### Clases y Entrenamiento
* **RN-05:** Una clase grupal tiene horario de inicio y fin.
* **RN-06:** Una clase grupal solo puede ser impartida por un entrenador, y solo los socios pueden asistir a ella.
* **RN-07:** Un entrenador puede atender a varios socios, pero cada socio tiene un solo entrenador personalizado a la vez.

#### Ventas y Personal
* **RN-08:** Una bebida solo puede venderse si hay existencias, y cada venta descuenta una unidad del *stock*.
* **RN-09:** Solo el dueño puede dar de alta y asignar al personal (entrenadores y recepcionistas).

#### Promoción
* **RN-10:** Un socio que sea estudiante y presente su credencial de estudiante vigente recibe un descuento del **25%** en la membresía que seleccione.

---

## 2. Requisitos Funcionales

| ID | Módulo | Descripción |
| :--- | :--- | :--- |
| **RF-01** | Clientes | Dar de alta a socios y visitantes registrando nombre, teléfono y fecha de registro. |
| **RF-02** | Clientes | Consultar, actualizar y dar de baja a un socio. |
| **RF-03** | Membresías y visitas | Registrar membresía (semanal, mensual o anual) y su pago, consultar vigencia y renovar calculando precio y fecha de vencimiento según tipo. |
| **RF-04** | Membresías y visitas | Registrar la visita de un visitante junto con su pago y consultar las visitas registradas. |
| **RF-05** | Acceso | Verificar acceso de socio o visitante mostrando identidad y si se concede el ingreso según membresía vigente o visita pagada hoy. |
| **RF-06** | Personal | Permitir al dueño dar de alta, consultar, actualizar y dar de baja a entrenadores y recepcionistas. |
| **RF-07** | Clases y entrenamiento | Crear, consultar, modificar y cancelar clases grupales (yoga, zumba) con horario inicio/fin, asignar entrenador e inscribir socios. |
| **RF-08** | Clases y entrenamiento | Asignar un entrenador a un socio y crear, consultar y actualizar su plan de ejercicios. |
| **RF-09** | Ventas | Registrar bebidas energéticas y existencias, registrar venta a socio o visitante descontando *stock* y consultar *stock* disponible. |
| **RF-10** | Promoción | Aplicar descuento de estudiante (25%) a la membresía seleccionada con credencial vigente, mostrando precio original y precio con descuento. |
| **RF-11** | Horario | Consultar el horario de atención (entre semana 07:00–22:00; fines de semana y festivos 08:00–15:00). |

### Justificación de Herencia y Polimorfismo en Java

* **Herencia (`extends`):**
    * `Persona` (clase abstracta base) → `Cliente` (abstracta) → `Socio` y `Visitante` (**RF-01**).
    * `Persona` → `Empleado` (abstracta) → `Recepcionista` y `Entrenador` (**RF-06**).
    * `Promocion` (clase abstracta) → `DescuentoEstudiante` (**RF-10**). *Nota:* `Promocion` es abstracta para permitir nuevas promociones futuras (p. ej., por membresía anual o cumpleaños) sin modificar `Membresia`.
* **Polimorfismo:**
    * Cálculo de precio y vigencia según el tipo de membresía (**RF-03**).
    * Verificación de acceso según si el cliente es `Socio` o `Visitante` (**RF-05**).
    * Cálculo del descuento según el tipo de `Promocion` (**RF-10**).

---

## 3. Diagrama de clases UML

Diseño orientado a objetos del sistema de gestión del gimnasio **POO Fitness**, una sucursal en Coatzacoalcos que ofrece membresías, visitas, clases grupales, entrenamiento personalizado y venta de bebidas energéticas.

El diagrama incluye:

- Clases con sus atributos y métodos, con su visibilidad (`+`, `-`).
- Multiplicidades y nombres de rol en cada relación.
- Herencia, composición, agregación, asociación y dependencia.
- Clases abstractas y enumeraciones.
- Organización por paquetes: personas, membresías, promociones, pagos, ventas, actividades, gestión y aplicación.

[Abrir el diagrama en draw.io](https://drive.google.com/file/d/139aXHoTPCNL6XBWpjmu_7s1y80lHetR3/view?usp=sharing)

El enlace abre la versión más reciente del archivo almacenado en Google Drive.

---

## 4. Modelado y fundamentos técnicos

### 4.1 Estructura de packages

```

poofitness/                      <- nombre del proyecto
├── src/
│   └── poofitness/              <- package raíz
│       ├── app/
│       │   ├── Main.java
│       │   └── MenuConsola.java
│       └── modelo/
│           ├── personas/
│           │   ├── Persona.java          (abstract)
│           │   ├── Cliente.java          (abstract)
│           │   ├── Empleado.java         (abstract)
│           │   ├── Socio.java
│           │   ├── Visitante.java
│           │   ├── Dueño.java
│           │   ├── Entrenador.java
│           │   └── Recepcionista.java
│           ├── membresias/
│           │   ├── Membresia.java        (abstract)
│           │   ├── MembresiaSemanal.java
│           │   ├── MembresiaMensual.java
│           │   └── MembresiaAnual.java
│           ├── promociones/
│           │   ├── Promocion.java        (abstract)
│           │   └── DescuentoEstudiante.java
│           ├── pagos/
│           │   ├── Pago.java
│           │   └── Visita.java
│           ├── acceso/
│           │   ├── ResultadoAcceso.java
│           │   └── HorarioAtencion.java
│           ├── actividades/
│           │   ├── ClaseGrupal.java
│           │   ├── TipoClase.java        (enum)
│           │   ├── EstadoClase.java      (enum)
│           │   └── PlanEjercicios.java
│           ├── ventas/
│           │   ├── Bebida.java
│           │   └── Venta.java
│           ├── gestion/
│           │   └── Gimnasio.java
│           └──.gitignore 
└── README.md

```
### 4.2 Justificación de los paquetes

| Nombre del paquete | ¿Para qué sirve? |
|---|---|
| poofitness | Paquete raíz del proyecto. Agrupa todo el código fuente de POO Fitness bajo un mismo espacio de nombres. |
| app | Punto de entrada y capa de interfaz: contiene `Main` y `MenuConsola`, por donde el recepcionista interactúa con el sistema. Solo pide datos y muestra resultados; no contiene lógica de negocio. |
| docs | Documentación del proyecto: diagramas UML. |
| excepciones | Excepciones propias que representan el incumplimiento de reglas de negocio (por ejemplo, stock insuficiente o membresía vencida). |
| modelo | Núcleo del sistema: contiene las clases del dominio del gimnasio, organizadas en subpaquetes por tema. |
| acceso | Control de acceso al gimnasio: resultado de la verificación (quién es y si puede entrar) y horario de atención. |
| actividades | Actividades del gimnasio: clases grupales (con su tipo y estado) y planes de ejercicio de los socios. |
| gestion | Clase `Gimnasio`, que coordina a los demás componentes (socios, ventas, clases y personal) sin concentrar la lógica de cada uno. |
| membresias | Jerarquía de membresías: `Membresia` abstracta y sus tipos (semanal, mensual y anual), que calculan costo y vigencia de forma polimórfica. |
| pagos | Registro de pagos y de visitas pagadas por los visitantes. |
| personas | Jerarquía de personas: `Persona` abstracta, de la que derivan clientes (socio y visitante), empleados (recepcionista y entrenador) y el dueño. |
| promociones | Promociones aplicables a las membresías: `Promocion` abstracta y `DescuentoEstudiante`, pensadas para agregar nuevas promociones sin modificar `Membresia`. |
| ventas | Venta de bebidas energéticas y control de sus existencias (stock). |
| test | Pruebas que verifican el cumplimiento de las reglas de negocio (por ejemplo, no vender sin stock o no permitir el acceso con membresía vencida). |

> **Nota: docs y test no son paquetes de Java como tal, sino carpetas del proyecto.**

---

## 5. Clases base y encapsulación - Trazabilidad
Implementación de clases con atributos protected, constructores y métodos getters/setters.

- Fragmento de clase `Persona`
```
// ABSTRACCIÓN:
public abstract class Persona {

    protected String nombre;
    protected String telefono;
    protected LocalDate fechaRegistro;

    public Persona(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.fechaRegistro = LocalDate.now();
    }

    //ENCAPSULACIÓN:
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }
}
```

- Fragmento de clase `Cliente` y `Empleado`
```
//HERENCIA:
public abstract class Cliente extends Persona {

    protected int idCliente;

    public Cliente(String nombre, String telefono) {
        super(nombre, telefono);
    }
    
//HERENCIA:
public abstract class Empleado extends Persona {

    protected int idEmpleado;
    protected boolean activo;

    public Empleado(String nombre, String telefono) {
        super(nombre, telefono);
    }
```
## 6. Herencia
Jerarquía de herencia (extends)

![Jerarquia Persona](img.png)

### Atributos/métodos que comparten:

**Herencia y Elementos Compartidos en el Modelo (`Persona`)**

Las subclases `Cliente`, `Dueno` y `Empleado` heredan de la clase abstracta `Persona`. Gracias a la herencia, comparten y gestionan los siguientes atributos y métodos:
   
   **Atributos heredados (`protected` `#`)**
   - `nombre: String`
   - `telefono: String`
   - `fechaRegistro: LocalDate`

   **Métodos heredados y compartidos (`public` `+`)**
   
   Métodos concretos heredados directamente (`Cliente`, `Dueno` y `Empleado`):
   - `getNombre(): String`
   - `getTelefono(): String`
   - `getFechaRegistro(): LocalDate`
   - `setTelefono(telefono: String): void`

   Método abstracto (`obtenerRol(): String {abstract}`):
   - Todas las subclases heredan la firma del método desde `Persona`, pero cada una debe implementarlo según su propio rol
   
   (`Dueno` ya lo declara explícitamente; `Cliente` y `Empleado` son clases abstractas, por lo que pueden implementarlo o delegarlo a sus propias subclases).

   Método sobrescrito (`toString(): String`):
   - Está definido en `Persona` y también en `Cliente`, `Dueno` y `Empleado`.

---
## 7. Trazabilidad 
Identificación de conceptos

|Concepto|Archivo donde aparecen|
|---|---|
|Abstracción| Membresia.java - Promocion.java
|Encapsulación| Persona.java - Gimnasio.java - Bebida.java - ResultadoAcceso.java - HorarioAtencion - Membresia.java - Pago.java - Visita.java - Promocion.java - Venta.java
|Herencia| MembresiaSemanal - MembresiaMensual - MembresiaAnual - Cliente.java - Empleado.java - Persona.java - DescuentoEstudiante.java
|Composición| Visitante
---

## 8. Enlace video: 
[Abre el video en Google Drive.](https://drive.google.com/file/d/1Jl-0VP2fp8xvKCh5NZvzLa2sL_B85q1f/view?usp=sharing)
> muchas gracias :)
---

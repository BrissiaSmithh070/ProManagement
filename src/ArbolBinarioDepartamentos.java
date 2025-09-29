import java.util.ArrayList;
import java.util.List;

class NodoEmpleado {
    String nombre;
    String puesto;
    List<String> tareas;
    NodoEmpleado izquierdo;
    NodoEmpleado derecho;

    public NodoEmpleado(String nombre, String puesto, List<String> tareas) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.tareas = tareas;
        this.izquierdo = null;
        this.derecho = null;
    }

    public String toString() {
        return puesto + ": " + nombre;
    }
}

class NodoDepartamento {
    String nombreDepartamento;
    NodoEmpleado raizEmpleados;
    NodoDepartamento izquierdo;
    NodoDepartamento derecho;

    // Referencias explícitas para facilitar acceso
    NodoEmpleado supervisor;
    NodoEmpleado gerente;
    NodoEmpleado colaborador;

    public NodoDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.raizEmpleados = null;
        this.izquierdo = null;
        this.derecho = null;

        this.supervisor = null;
        this.gerente = null;
        this.colaborador = null;
    }

    // Insertar empleado y actualizar referencias a supervisor, gerente y colaborador
    public void insertEmpleado(String nombre, String puesto, List<String> tareas) {
        raizEmpleados = insertEmpleadoRecursivo(raizEmpleados, nombre, puesto, tareas);
        // Actualizar referencia según puesto
        NodoEmpleado nuevoEmpleado = searchEmpleado(nombre);
        if (nuevoEmpleado != null) {
            switch (puesto.toLowerCase()) {
                case "supervisor":
                    this.supervisor = nuevoEmpleado;
                    break;
                case "gerente":
                    this.gerente = nuevoEmpleado;
                    break;
                case "colaborador":
                    this.colaborador = nuevoEmpleado;
                    break;
            }
        }
    }

    public NodoEmpleado insertEmpleadoRecursivo(NodoEmpleado nodo, String nombre, String puesto, List<String> tareas) {
        if (nodo == null) {
            return new NodoEmpleado(nombre, puesto, tareas);
        }
        if (nombre.compareTo(nodo.nombre) < 0) {
            nodo.izquierdo = insertEmpleadoRecursivo(nodo.izquierdo, nombre, puesto, tareas);
        } else {
            nodo.derecho = insertEmpleadoRecursivo(nodo.derecho, nombre, puesto, tareas);
        }
        return nodo;
    }

    public NodoEmpleado searchEmpleado(String nombre) {
        return searchEmpleadoRecursivo(raizEmpleados, nombre);
    }

    public NodoEmpleado searchEmpleadoRecursivo(NodoEmpleado nodo, String nombre) {
        if (nodo == null || nodo.nombre.equals(nombre)) {
            return nodo;
        }
        NodoEmpleado encontrado = searchEmpleadoRecursivo(nodo.izquierdo, nombre);
        if (encontrado != null) {
            return encontrado;
        }
        return searchEmpleadoRecursivo(nodo.derecho, nombre);
    }

    public void displayEmpleados() {
        System.out.println("Departamento: " + nombreDepartamento);
        displayEmpleadosRecursivo(raizEmpleados, "  ");
    }

    public void displayEmpleadosRecursivo(NodoEmpleado nodo, String indentacion) {
        if (nodo != null) {
            System.out.println(indentacion + nodo);
            displayEmpleadosRecursivo(nodo.izquierdo, indentacion + "  ");
            displayEmpleadosRecursivo(nodo.derecho, indentacion + "  ");
        }
    }
}

public class ArbolBinarioDepartamentos {
    NodoDepartamento raiz;

    public ArbolBinarioDepartamentos() {
        inicializarArbol();
    }

    /*
     * Método de inicialización
     * Construye toda la estructura de departamentos y empleados
     */
    void inicializarArbol() {
        raiz = new NodoDepartamento("Multicentro MX");

        NodoDepartamento hogar = new NodoDepartamento("Hogar");

        NodoDepartamento papeleria = new NodoDepartamento("Papeleria");
        List<String> tareas1 = new ArrayList<>();
        tareas1.add("Supervisar orden y limpieza");
        tareas1.add("Asignar tareas urgentes");
        tareas1.add("Registrar entregas especiales");
        papeleria.insertEmpleado("Oscar Molina", "Supervisor", tareas1);

        List<String> tareas2 = new ArrayList<>();
        tareas2.add("Organizar productos escolares");
        tareas2.add("Registrar ventas en sistema");
        tareas2.add("Reportar necesidades urgentes");
        papeleria.insertEmpleado("Sergio Morales", "Colaborador", tareas2);

        NodoDepartamento alimentos = new NodoDepartamento("Alimentos");
        List<String> tareas3 = new ArrayList<>();
        tareas3.add("Supervisar higiene y seguridad");
        tareas3.add("Coordinar atencion a quejas alimenticias");
        tareas3.add("Registrar productos perecederos");
        alimentos.insertEmpleado("Camila Leon", "Supervisor", tareas3);

        List<String> tareas4 = new ArrayList<>();
        tareas4.add("Organizar productos por fecha de caducidad");
        tareas4.add("Actualizar inventario en sistema");
        tareas4.add("Reportar productos en mal estado");
        alimentos.insertEmpleado("Daniela Fuentes", "Colaborador", tareas4);

        hogar.izquierdo = papeleria;
        hogar.derecho = alimentos;

        NodoDepartamento tecnologia = new NodoDepartamento("Tecnologia");

        NodoDepartamento electrodomesticos = new NodoDepartamento("Electrodomesticos");
        List<String> tareas5 = new ArrayList<>();
        tareas5.add("Supervisar exhibicion de electrodomesticos");
        tareas5.add("Coordinar garantias y devoluciones");
        tareas5.add("Registrar ventas especiales");
        electrodomesticos.insertEmpleado("Carlos Diaz", "Supervisor", tareas5);

        List<String> tareas6 = new ArrayList<>();
        tareas6.add("Organizar productos por categoria");
        tareas6.add("Actualizar precios en sistema");
        tareas6.add("Reportar productos defectuosos");
        electrodomesticos.insertEmpleado("Ana Torres", "Colaborador", tareas6);

        NodoDepartamento computo = new NodoDepartamento("Computo");
        List<String> tareas7 = new ArrayList<>();
        tareas7.add("Supervisar equipos de computo");
        tareas7.add("Asignar tareas tecnicas urgentes");
        tareas7.add("Registrar soporte tecnico especializado");
        computo.insertEmpleado("Alejandro Cruz", "Supervisor", tareas7);

        List<String> tareas8 = new ArrayList<>();
        tareas8.add("Dar soporte tecnico basico");
        tareas8.add("Actualizar base de datos de productos");
        tareas8.add("Reportar incidencias tecnicas");
        computo.insertEmpleado("Fernando Vargas", "Colaborador", tareas8);

        tecnologia.izquierdo = electrodomesticos;
        tecnologia.derecho = computo;

        raiz.izquierdo = hogar;
        raiz.derecho = tecnologia;
    }

    // Mostrar toda la estructura: departamentos y sus empleados
    void displayEstructuraCompleta() {
        displayEstructuraRecursiva(raiz, "");
    }

    void displayEstructuraRecursiva(NodoDepartamento nodo, String indentacion) {
        if (nodo != null) {
            System.out.println(indentacion + nodo.nombreDepartamento);

            if (nodo.raizEmpleados != null) {
                displayEmpleadosDesdeNodo(nodo.raizEmpleados, indentacion + "  ");
            }

            displayEstructuraRecursiva(nodo.izquierdo, indentacion + "  ");
            displayEstructuraRecursiva(nodo.derecho, indentacion + "  ");
        }
    }

    void displayEmpleadosDesdeNodo(NodoEmpleado nodo, String indentacion) {
        if (nodo != null) {
            System.out.println(indentacion + nodo);
            displayEmpleadosDesdeNodo(nodo.izquierdo, indentacion + "  ");
            displayEmpleadosDesdeNodo(nodo.derecho, indentacion + "  ");
        }
    }

    // Buscar un empleado en toda la empresa
    NodoEmpleado searchEmpleadoGlobal(String nombre) {
        return buscarEmpleadoEnEmpresa(raiz, nombre);
    }

    NodoEmpleado buscarEmpleadoEnEmpresa(NodoDepartamento nodo, String nombre) {
        if (nodo == null) return null;

        if (nodo.raizEmpleados != null) {
            NodoEmpleado empleado = nodo.searchEmpleado(nombre);
            if (empleado != null) return empleado;
        }

        NodoEmpleado encontrado = buscarEmpleadoEnEmpresa(nodo.izquierdo, nombre);
        if (encontrado != null) return encontrado;

        return buscarEmpleadoEnEmpresa(nodo.derecho, nombre);
    }

    void displayTareasEmpleado(String nombreEmpleado) {
        NodoEmpleado empleado = searchEmpleadoGlobal(nombreEmpleado);
        if (empleado != null) {
            System.out.println("Tareas de " + empleado.nombre + " (" + empleado.puesto + "):");
            for (int i = 0; i < empleado.tareas.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + empleado.tareas.get(i));
            }
        } else {
            System.out.println("Empleado " + nombreEmpleado + " no encontrado.");
        }
    }

    int contarTotalTareas() {
        return contarTareasRecursivo(raiz);
    }

    int contarTareasRecursivo(NodoDepartamento nodo) {
        if (nodo == null) return 0;

        int tareasActuales = contarTareasEmpleados(nodo.raizEmpleados);

        int tareasIzquierda = contarTareasRecursivo(nodo.izquierdo);
        int tareasDerecha = contarTareasRecursivo(nodo.derecho);

        return tareasActuales + tareasIzquierda + tareasDerecha;
    }

    int contarTareasEmpleados(NodoEmpleado nodo) {
        if (nodo == null) return 0;

        return nodo.tareas.size() +
               contarTareasEmpleados(nodo.izquierdo) +
               contarTareasEmpleados(nodo.derecho);
    }

    double calcularTiempoEstimadoTotal(int minutosPorTarea) {
        int totalTareas = contarTotalTareas();
        return totalTareas * minutosPorTarea / 60.0; // horas
    }

    void analizarDistribucionTareas() {
        System.out.println("\n=== ANALISIS DE DISTRIBUCION DE TAREAS ===");
        int totalTareas = contarTotalTareas();
        System.out.println("Total de tareas en la empresa: " + totalTareas);

        if (raiz != null) {
            analizarBalanceoRecursivo(raiz, "");
        }
    }

    void analizarBalanceoRecursivo(NodoDepartamento nodo, String indentacion) {
        if (nodo == null) return;

        int tareasIzquierda = contarTareasRecursivo(nodo.izquierdo);
        int tareasDerecha = contarTareasRecursivo(nodo.derecho);
        int tareasActuales = contarTareasEmpleados(nodo.raizEmpleados);
        int totalDepartamento = tareasActuales + tareasIzquierda + tareasDerecha;

        System.out.println(indentacion + "Departamento: " + nodo.nombreDepartamento);
        System.out.println(indentacion + "  Tareas propias: " + tareasActuales);
        System.out.println(indentacion + "  Tareas subdepto izq: " + tareasIzquierda);
        System.out.println(indentacion + "  Tareas subdepto der: " + tareasDerecha);
        System.out.println(indentacion + "  Total: " + totalDepartamento);

        if (totalDepartamento > 0) {
            double porcentajeIzq = (tareasIzquierda * 100.0) / totalDepartamento;
            double porcentajeDer = (tareasDerecha * 100.0) / totalDepartamento;

            if (porcentajeIzq > 60 || porcentajeDer > 60) {
                System.out.println(indentacion + "  ADVERTENCIA: Hay desbalance aqui");
                System.out.println(indentacion + "     Seria bueno redistribuir tareas");
                System.out.println(indentacion + "     Proporcion: " +
                    String.format("%.1f%% - %.1f%%", porcentajeIzq, porcentajeDer));
            } else {
                System.out.println(indentacion + "  OK: Bien balanceado");
            }
        }

        analizarBalanceoRecursivo(nodo.izquierdo, indentacion + "  ");
        analizarBalanceoRecursivo(nodo.derecho, indentacion + "  ");
    }

    // Nuevo método para obtener lista plana de todos los departamentos en el árbol
    public List<NodoDepartamento> getDepartamentos() {
        List<NodoDepartamento> lista = new ArrayList<>();
        llenarListaDepartamentos(raiz, lista);
        return lista;
    }

    private void llenarListaDepartamentos(NodoDepartamento nodo, List<NodoDepartamento> lista) {
        if (nodo != null) {
            lista.add(nodo);
            llenarListaDepartamentos(nodo.izquierdo, lista);
            llenarListaDepartamentos(nodo.derecho, lista);
        }
    }

    public static void main(String[] args) {
        ArbolBinarioDepartamentos empresa = new ArbolBinarioDepartamentos();

        System.out.println("=== ESTRUCTURA DE LA EMPRESA ===");
        empresa.displayEstructuraCompleta();

        System.out.println("\n=== TAREAS DE EMPLEADOS ===");
        empresa.displayTareasEmpleado("Daniela Fuentes");
        System.out.println();
        empresa.displayTareasEmpleado("Fernando Vargas");
        
        // Estadísticas usando recursividad
        System.out.println("\n=== ESTADISTICAS ===");
        int totalTareas = empresa.contarTotalTareas();
        System.out.println("Total de tareas en la empresa: " + totalTareas);
        
        double tiempoEstimado = empresa.calcularTiempoEstimadoTotal(30);
        System.out.println("Tiempo estimado (30 min/tarea): " + 
            String.format("%.1f", tiempoEstimado) + " horas");
        
        // Análisis de distribución con divide y vencerás
        empresa.analizarDistribucionTareas();
    }
}
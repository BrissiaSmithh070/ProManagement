public class Organizador {

    LinkedList<NodoDepartamento> listaDepartamentos;
    Cola<String> colaTareasSupervisores;
    PilaGenerica<String> pilaTareasColaboradores;

    public Organizador(ArbolBinarioDepartamentos base) {
        listaDepartamentos = new LinkedList<>(LinkedList.ListType.SIMPLE);
        colaTareasSupervisores = new Cola<>();
        pilaTareasColaboradores = new PilaGenerica<>();

        // Cambia base.departamentos por base.getDepartamentos()
        for (NodoDepartamento dep : base.getDepartamentos()) {
            listaDepartamentos.insertAtBeginning(dep);
        }

        for (NodoDepartamento dep : base.getDepartamentos()) {
            for (String tarea : dep.supervisor.tareas) {
                colaTareasSupervisores.enqueue(dep.nombreDepartamento + " - " + dep.supervisor.nombre + ": " + tarea);
            }
        }

        for (NodoDepartamento dep : base.getDepartamentos()) {
            for (String tarea : dep.colaborador.tareas) {
                pilaTareasColaboradores.push(dep.nombreDepartamento + " - " + dep.colaborador.nombre + ": " + tarea);
            }
        }
    }

    public void mostrarTodo() {
        System.out.println("=== Departamentos y Empleados ===");
        Node<NodoDepartamento> current = listaDepartamentos.head;
        while (current != null) {
            NodoDepartamento dep = current.data;
            System.out.println("Departamento: " + dep.nombreDepartamento);
            System.out.println(" - Supervisor: " + dep.supervisor.nombre);
            System.out.println(" - Gerente: " + dep.gerente.nombre);
            System.out.println(" - Colaborador: " + dep.colaborador.nombre);
            current = current.next;
        }

        System.out.println("\n=== Cola de tareas supervisores ===");
        System.out.println(colaTareasSupervisores);

        System.out.println("\n=== Pila de tareas colaboradores ===");
        System.out.println(pilaTareasColaboradores);
    }
}
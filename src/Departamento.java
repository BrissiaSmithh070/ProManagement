//Genera el nodo de los departamento para que la clase BaseDeDatos pueda utilizarlo
//Tambien se declara con que informacion se llena un departamento.

public class Departamento {
    String nombre;
    Empleado supervisor;
    Empleado colaborador;

    public Departamento(String nombre, Empleado supervisor, Empleado colaborador) {
        this.nombre = nombre;
        this.supervisor = supervisor;
        this.colaborador = colaborador;
    }
}

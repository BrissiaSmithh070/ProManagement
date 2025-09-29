// Se genera el nodo para empleados y que la clase BaseDeDatos pueda almacenar los nombre de los empleados

import java.util.List;

public class Empleado {
    String nombre;
    List<String> tareas;

    public Empleado(String nombre, List<String> tareas) {
        this.nombre = nombre;
        this.tareas = tareas;
    }
}

import java.util.ArrayList;
import java.util.List;

public class BaseDeDatos {

    List<Departamento> departamentos = new ArrayList<>();
    List<String> papelera = new ArrayList<>();

    public BaseDeDatos() {
        
        departamentos.add(new Departamento(
            "Moda",
            new Empleado("Claudia Mendoza", List.of(
                "Supervisar exhibicion de productos",
                "Coordinar atencion a clientes",
                "Registrar tareas completadas"
            )),
            new Empleado("Sandra Delgado", List.of(
                "Organizar productos por categoria",
                "Actualizar precios en sistema",
                "Reportar productos faltantes"
            ))
        ));

        departamentos.add(new Departamento(
            "Papeleria",
            new Empleado("Oscar Molina", List.of(
                "Supervisar orden y limpieza",
                "Asignar tareas urgentes",
                "Registrar entregas especiales"
            )),
            new Empleado("Sergio Morales", List.of(
                "Organizar productos escolares",
                "Registrar ventas en sistema",
                "Reportar necesidades urgentes"
            ))
        ));

        departamentos.add(new Departamento(
            "Alimentos",
            new Empleado("Camila Leon", List.of(
                "Supervisar higiene y seguridad",
                "Coordinar atencion a quejas alimenticias",
                "Registrar productos perecederos"
            )),
            new Empleado("Daniela Fuentes", List.of(
                "Organizar productos por fecha de caducidad",
                "Actualizar inventario en sistema",
                "Reportar productos en mal estado"
            ))
        ));
    }
}
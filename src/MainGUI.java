import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.HashMap;
import java.util.Map;

public class MainGUI extends Application {

    // Map para estructuras
    static Map<String, LinkedList<Object>> listas = new HashMap<>();
    static Map<String, PilaGenerica<Object>> pilas = new HashMap<>();
    static Map<String, Cola<Object>> colas = new HashMap<>();

    TextArea listasArea = new TextArea();
    TextArea pilasArea = new TextArea();
    TextArea colasArea = new TextArea();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Pro Management");

        // --- Botones principales ---
        Button listasBtn = new Button("Departamento/Empleados");
        Button pilasBtn = new Button("Tareas diarias");
        Button colasBtn = new Button("Tareas Urgentes");
        Button salirBtn = new Button("Salir");

        listasBtn.setMaxWidth(Double.MAX_VALUE);
        pilasBtn.setMaxWidth(Double.MAX_VALUE);
        colasBtn.setMaxWidth(Double.MAX_VALUE);
        salirBtn.setMaxWidth(Double.MAX_VALUE);

        VBox mainMenu = new VBox(10, listasBtn, pilasBtn, colasBtn, salirBtn);
        mainMenu.setPadding(new Insets(20));
        mainMenu.setStyle("-fx-alignment: center;");

        Scene mainScene = new Scene(mainMenu, 300, 250);

        // --- Escena Listas ---
        VBox listasLayout = new VBox(10);
        listasLayout.setPadding(new Insets(10));

        TextField listaNombre = new TextField();
        listaNombre.setPromptText("Nombre del departamento");

        Button crearListaBtn = new Button("Crear Dpto.");
        Button eliminarListaBtn = new Button("Eliminar Dpto.");
        Button insertarBtn = new Button("Insertar Empleado");
        Button eliminarBtn = new Button("Eliminar Empleado");
        Button buscarBtn = new Button("Buscar Empleado");
        Button volverListas = new Button("Volver al menu");

        listasArea.setEditable(false);

        listasLayout.getChildren().addAll(
                new Label("Gestion de Departamentos:"),
                listaNombre, crearListaBtn, eliminarListaBtn,
                insertarBtn, eliminarBtn, buscarBtn,
                new Label("Contenido:"), listasArea,
                volverListas
        );

        Scene listasScene = new Scene(listasLayout, 400, 500);

        // --- Escena Pilas ---
        VBox pilasLayout = new VBox(10);
        pilasLayout.setPadding(new Insets(10));

        TextField pilaNombre = new TextField();
        pilaNombre.setPromptText("Nombre del Dpto.");

        Button crearPilaBtn = new Button("Generar tareas de Dpto.");
        Button eliminarPilaBtn = new Button("Eliminar Dpto.");
        Button seleccionarPilaBtn = new Button("Seleccionar y Operar Dpto.");
        Button volverPilas = new Button("Volver al menu");

        pilasArea.setEditable(false);

        pilasLayout.getChildren().addAll(
            new Label("Gestor de Tareas Diarias:"),
            pilaNombre, crearPilaBtn, seleccionarPilaBtn, eliminarPilaBtn,
            pilasArea, volverPilas
        );


        Scene pilasScene = new Scene(pilasLayout, 400, 400);

        // --- Escena Colas ---
        VBox colasLayout = new VBox(10);
        colasLayout.setPadding(new Insets(10));

        TextField colaNombre = new TextField();
        colaNombre.setPromptText("Nombre del departamento. ");

        Button crearColaBtn = new Button("Agregar Departamento. ");
        Button eliminarColaBtn = new Button("Eliminar Dpto.");
        Button seleccionarColaBtn = new Button("Seleccionar y Operar Dpto.");
        Button volverColas = new Button("Volver al menu");

        colasArea.setEditable(false);

        colasLayout.getChildren().addAll(
            new Label("Gestor de tareas urgentes:"),
            colaNombre, crearColaBtn, seleccionarColaBtn, eliminarColaBtn,
            colasArea, volverColas
        );


        Scene colasScene = new Scene(colasLayout, 400, 400);

        // --- Inicializar datos precargados ---
        initData();

        // --- Actualizar áreas con datos precargados ---
        actualizarListasArea(listasArea);
        actualizarPilasArea(pilasArea);
        actualizarColasArea(colasArea);

        // --- Botones Listas ---
        crearListaBtn.setOnAction(e -> {
            String nombre = listaNombre.getText().trim();
            if (nombre.isEmpty()) {
                showAlert("Error", "Debe ingresar un Dpto.");
                return;
            }
            if (listas.containsKey(nombre)) {
                showAlert("Error", "Ya existe un departamento con ese nombre.");
                return;
            }
            LinkedList<Object> nuevaLista = new LinkedList<>(LinkedList.ListType.SIMPLE);
            listas.put(nombre, nuevaLista);
            showAlert("Exito", "Departamento creado correctamente.");
            actualizarListasArea(listasArea);
        });

        eliminarListaBtn.setOnAction(e -> {
            ChoiceDialog<String> dialog = new ChoiceDialog<>();
            dialog.setTitle("Eliminar Departamento.");
            dialog.setHeaderText(null);
            dialog.setContentText("Seleccione el departamento a eliminar:");
            dialog.getItems().addAll(listas.keySet());
            dialog.setSelectedItem(dialog.getItems().isEmpty() ? null : dialog.getItems().get(0));

            dialog.showAndWait().ifPresent(nombreLista -> {
                listas.remove(nombreLista);
                showAlert("Departamento eliminado", "El Dpto. '" + nombreLista + "' fue eliminado.");
                actualizarListasArea(listasArea);
            });
        });

        insertarBtn.setOnAction(e -> {
            LinkedList<Object> lista = seleccionarListaDialog("Insertar elemento");
            if (lista != null) {
                Object value = leerValorDialog("Insertar");
                if (value != null) {
                    lista.insert(value);
                    showAlert("Exito", "Elemento insertado: " + value);
                    actualizarListasArea(listasArea);
                }
            }
        });

        eliminarBtn.setOnAction(e -> {
            LinkedList<Object> lista = seleccionarListaDialog("Eliminar elemento");
            if (lista != null) {
                Object value = leerValorDialog("Eliminar");
                if (value != null) {
                    boolean result = lista.delete(value);
                    showAlert("Resultado", result ? "Elemento eliminado" : "No se encontro.");
                    actualizarListasArea(listasArea);
                }
            }
        });

        buscarBtn.setOnAction(e -> {
            LinkedList<Object> lista = seleccionarListaDialog("Buscar elemento");
            if (lista != null) {
                Object value = leerValorDialog("Buscar");
                if (value != null) {
                    boolean result = lista.search(value);
                    showAlert("Resultado", result ? "Elemento encontrado" : "No se encontro.");
                }
            }
        });

        volverListas.setOnAction(e -> primaryStage.setScene(mainScene));

        // --- Botones Pilas ---
        crearPilaBtn.setOnAction(e -> {
            String nombre = pilaNombre.getText().trim();
            if (nombre.isEmpty()) {
                showAlert("Error", "Ingrese nombre de Dpto.");
                return;
            }
            if (pilas.containsKey(nombre)) {
                showAlert("Error", "Ya existe este Dpto.");
                return;
            }
            pilas.put(nombre, new PilaGenerica<>());
            showAlert("Exito", "Dpto. "+ nombre + " agregado.");
            actualizarPilasArea(pilasArea);
        });

        eliminarPilaBtn.setOnAction(e -> {
            ChoiceDialog<String> dialog = new ChoiceDialog<>();
            dialog.setTitle("Eliminar Dpto.");
            dialog.setHeaderText(null);
            dialog.setContentText("Seleccione el Dpto. a eliminar:");
            dialog.getItems().addAll(pilas.keySet());
            dialog.setSelectedItem(dialog.getItems().isEmpty() ? null : dialog.getItems().get(0));

            dialog.showAndWait().ifPresent(nombrePila -> {
                pilas.remove(nombrePila);
                showAlert("Departamento eliminado", "Se elimino la pila de '" + nombrePila + "'");
                actualizarPilasArea(pilasArea);
            });
        });

        seleccionarPilaBtn.setOnAction(e -> {
            PilaGenerica<Object> pila = seleccionarPilaDialog();
            if (pila != null) operarPilaDialog(pila);
            actualizarPilasArea(pilasArea);
        });

        volverPilas.setOnAction(e -> primaryStage.setScene(mainScene));

        // --- Botones Colas ---
        crearColaBtn.setOnAction(e -> {
            String nombre = colaNombre.getText().trim();
            if (nombre.isEmpty()) {
                showAlert("Error", "Ingrese nombre del departamento.");
                return;
            }
            if (colas.containsKey(nombre)) {
                showAlert("Error", "Ya existe este Dpto.");
                return;
            }
            colas.put(nombre, new Cola<>());
            showAlert("Exito", nombre + " agregado.");
            actualizarColasArea(colasArea);
        });

        eliminarColaBtn.setOnAction(e -> {
            ChoiceDialog<String> dialog = new ChoiceDialog<>();
            dialog.setTitle("Eliminar Dpto.");
            dialog.setHeaderText(null);
            dialog.setContentText("Seleccione el Dpto. a eliminar:");
            dialog.getItems().addAll(colas.keySet());
            dialog.setSelectedItem(dialog.getItems().isEmpty() ? null : dialog.getItems().get(0));

            dialog.showAndWait().ifPresent(nombreCola -> {
                colas.remove(nombreCola);
                showAlert("Departamento eliminado", "Se elimino la cola de '" + nombreCola + "'");
                actualizarColasArea(colasArea);
            });
        });


        seleccionarColaBtn.setOnAction(e -> {
            Cola<Object> cola = seleccionarColaDialog();
            if (cola != null) operarColaDialog(cola);
            actualizarColasArea(colasArea);
        });

        volverColas.setOnAction(e -> primaryStage.setScene(mainScene));

        // --- Botones menú principal ---
        listasBtn.setOnAction(e -> primaryStage.setScene(listasScene));
        pilasBtn.setOnAction(e -> primaryStage.setScene(pilasScene));
        colasBtn.setOnAction(e -> primaryStage.setScene(colasScene));
        salirBtn.setOnAction(e -> primaryStage.close());

        primaryStage.setScene(mainScene);
        primaryStage.show();
    }

    private void initData() {
    ArbolBinarioDepartamentos bd = new ArbolBinarioDepartamentos();

    // Llenar listas con departamentos y empleados, solo si tienen info
    for (NodoDepartamento depto : bd.getDepartamentos()) {
        // Validar que supervisor y colaborador existan y tengan nombres válidos
        if (depto.supervisor != null && depto.colaborador != null
            && depto.supervisor.nombre != null && !depto.supervisor.nombre.isEmpty()
            && depto.colaborador.nombre != null && !depto.colaborador.nombre.isEmpty()) {

            LinkedList<Object> empleadosDepto = new LinkedList<>(LinkedList.ListType.SIMPLE);
            empleadosDepto.insert("Supervisor: "+ depto.supervisor.nombre);
            empleadosDepto.insert("Colaborador: "+ depto.colaborador.nombre);

            listas.put(depto.nombreDepartamento, empleadosDepto);
        }
    }

    // Similar filtrado para colas y pilas de tareas
    for (NodoDepartamento depto : bd.getDepartamentos()) {
        if (depto.supervisor != null && depto.supervisor.tareas != null) {
            Cola<Object> colaTareasSupervisor = new Cola<>();
            for (String tarea : depto.supervisor.tareas) {
                colaTareasSupervisor.enqueue(tarea);
            }
            colas.put(depto.nombreDepartamento + ": " + depto.colaborador.nombre, colaTareasSupervisor);
        }
        if (depto.colaborador != null && depto.colaborador.tareas != null) {
            PilaGenerica<Object> pilaTareasColaborador = new PilaGenerica<>();
            for (String tarea : depto.colaborador.tareas) {
                pilaTareasColaborador.push(tarea);
            }
            pilas.put(depto.nombreDepartamento + ": " + depto.colaborador.nombre, pilaTareasColaborador);
        }
    }
}

    // Actualiza el área de listas
    private void actualizarListasArea(TextArea area) {
        StringBuilder sb = new StringBuilder();
        listas.forEach((nombre, lista) -> {
            sb.append(nombre).append(": ");
            Node<Object> current = lista.head;
            while (current != null) {
                sb.append(current.data).append(" -> ");
                current = current.next;
            }
            sb.append("null\n");
        });
        area.setText(sb.toString());
    }

    // Actualiza el área de pilas
    private void actualizarPilasArea(TextArea area  ) {
        StringBuilder sb = new StringBuilder();
        pilas.forEach((nombre, pila) -> {
            sb.append(nombre).append(": ").append(pila.toString()).append("\n");

        });
        area.setText(sb.toString());
    }

    // Actualiza el área de colas
    private void actualizarColasArea(TextArea area) {
        StringBuilder sb = new StringBuilder();
        colas.forEach((nombre, cola) -> {
            sb.append(nombre).append(": ").append(cola.toString()).append("\n");
        });

        area.setText(sb.toString());
    }

    // Métodos auxiliares para seleccionar listas, pilas y colas y operar con ellas

    private LinkedList<Object> seleccionarListaDialog(String accion) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>();
        dialog.setTitle(accion);
        dialog.setHeaderText(null);
        dialog.setContentText("Seleccione el Dpto.:");
        dialog.getItems().addAll(listas.keySet());
        dialog.setSelectedItem(dialog.getItems().isEmpty() ? null : dialog.getItems().get(0));
        return dialog.showAndWait().map(listas::get).orElse(null);
    }

    private PilaGenerica<Object> seleccionarPilaDialog() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>();
        dialog.setTitle("Seleccionar Dpto.");
        dialog.setHeaderText(null);
        dialog.setContentText("Seleccione el Dpto.:");
        dialog.getItems().addAll(pilas.keySet());
        dialog.setSelectedItem(dialog.getItems().isEmpty() ? null : dialog.getItems().get(0));
        return dialog.showAndWait().map(pilas::get).orElse(null);
    }

    private Cola<Object> seleccionarColaDialog() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>();
        dialog.setTitle("Seleccionar Dpto.");
        dialog.setHeaderText(null);
        dialog.setContentText("Seleccione el Dpto.:");
        dialog.getItems().addAll(colas.keySet());
        dialog.setSelectedItem(dialog.getItems().isEmpty() ? null : dialog.getItems().get(0));
        return dialog.showAndWait().map(colas::get).orElse(null);
    }

    private Object leerValorDialog(String accion) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(accion);
        dialog.setHeaderText(null);
        dialog.setContentText("Ingrese el valor:");
        return dialog.showAndWait().orElse(null);
    }

    private void operarPilaDialog(PilaGenerica<Object> pila) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Ingresar", "Borrar", "Ver Tarea");
        dialog.setTitle("Operar Dpto.");
        dialog.setHeaderText(null);
        dialog.setContentText("Seleccione la operacion:");

        dialog.showAndWait().ifPresent(op -> {
            switch (op) {
                case "Ingresar" -> {
                    Object val = leerValorDialog("Ingresar");
                    if (val != null) pila.push(val);
                }
                case "Borrar" -> pila.pop();
                case "Ver Tarea" -> {
                    Object val = pila.peek();
                    showAlert("Ver Tarea", val != null ? val.toString() : "Sin tareas pendientes :D");
                }
            }
        });
    }

    private void operarColaDialog(Cola<Object> cola) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Agregar", "Borrar", "Ver Urgente");
        dialog.setTitle("Operar Departamento");
        dialog.setHeaderText(null);
        dialog.setContentText("Seleccione la operacion:");

        dialog.showAndWait().ifPresent(op -> {
            switch (op) {
                case "Agregar" -> {
                    Object val = leerValorDialog("Agregar");
                    if (val != null) cola.enqueue(val);
                }
                case "Borrar" -> cola.dequeue();
                case "Ver Urgente" -> {
                    Object val = cola.peek();
                    showAlert("Ver Urgente", val != null ? val.toString() : "Sin Tareas Urgentes :D");
                }
            }
        });
    }

    private void showAlert(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
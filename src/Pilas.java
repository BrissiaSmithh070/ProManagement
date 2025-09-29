public class Pilas {
    // -------- Clase Node --------
    static class Node<T> {
        T data;
        Node<T> next;
        Node<T> prev;

        public Node(T data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // -------- Clase LinkedList para la pila --------
    static class LinkedList<T> {
        public enum ListType { SIMPLE, DOBLE, CIRCULAR }

        Node<T> head;
        boolean isDouble;

        public LinkedList(ListType type) {
            switch (type) {
                case SIMPLE -> isDouble = false;
                case DOBLE -> isDouble = true;
                case CIRCULAR -> isDouble = false; // en pila no aplicamos circular
            }
            head = null;
        }

        public void push(T data) {
            Node<T> newNode = new Node<>(data);
            newNode.next = head;
            if (isDouble && head != null) {
                head.prev = newNode;
            }
            head = newNode;
        }

        public T pop() {
            if (head == null) return null;
            T data = head.data;
            head = head.next;
            if (isDouble && head != null) {
                head.prev = null;
            }
            return data;
        }

        public T peek() {
            return (head != null) ? head.data : null;
        }

        public boolean isEmpty() {
            return head == null;
        }

        public void display() {
            if (head == null) {
                System.out.println("La pila esta vacia.");
                return;
            }
            Node<T> current = head;
            System.out.println("Historial de comandos:");
            while (current != null) {
                System.out.println("- " + current.data);
                current = current.next;
            }
        }
    }

    // -------- Clase CommandStack --------
    public static class CommandStack {
        private LinkedList<String> stack;

        public CommandStack() {
            stack = new LinkedList<>(LinkedList.ListType.SIMPLE);
        }

        public void ejecutarComando(String comando) {
            stack.push(comando);
            System.out.println("Ejecutando: " + comando);
        }

        public void deshacerUltimo() {
            String ultimo = stack.pop();
            if (ultimo != null) {
                System.out.println("Deshacer comando: " + ultimo);
            } else {
                System.out.println("No hay comandos para deshacer");
            }
        }

        public void comandoActual() {
            String actual = stack.peek();
            if (actual != null) {
                System.out.println("Ultimo comando ejecutado: " + actual);
            } else {
                System.out.println("No hay comandos ejecutados");
            }
        }

        public void mostrarHistorial() {
            stack.display();
        }
    }
}
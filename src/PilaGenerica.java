public class PilaGenerica<T> {
    private LinkedList<T> stack;

    public PilaGenerica() {
        stack = new LinkedList<>(LinkedList.ListType.SIMPLE);
    }

    // Agrega un elemento a la pila (push)
    public void push(T dato) {
        stack.insertAtBeginning(dato); // insertar al inicio para LIFO
    }

    // Elimina y devuelve el elemento superior (pop)
    public T pop() {
        return stack.deleteFromBeginning();
    }

    // Devuelve el elemento superior sin eliminarlo (peek)
    public T peek() {
        return stack.getFirst();
    }

    // Muestra todo el contenido de la pila
    public void display() {
        System.out.println(stack.toString());
    }

    // Verifica si la pila está vacía
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}
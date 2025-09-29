public class LinkedList<T> {
    public enum ListType { SIMPLE, DOBLE, CIRCULAR }

    Node<T> head;
    boolean isDouble;
    boolean isCircular;

    public LinkedList(ListType type) {
        switch (type) {
            case SIMPLE -> { isDouble = false; isCircular = false; }
            case DOBLE -> { isDouble = true;  isCircular = false; }
            case CIRCULAR -> { isDouble = false; isCircular = true; }
        }
        head = null;
    }

    // ---------- MÉTODOS PARA PILA / LISTA ----------

    public void insertAtBeginning(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            if (isCircular) {
                head.next = head;
                if (isDouble) head.prev = head;
            }
            return;
        }
        newNode.next = head;
        if (isDouble) head.prev = newNode;

        if (isCircular) {
            Node<T> last = head;
            while (last.next != head && last.next != null) last = last.next;
            last.next = newNode;
            if (isDouble) head.prev = newNode;
        }

        head = newNode;
    }

    //Funcion de insertar
    public void insert(T data) { // insertar al final
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            if (isCircular) {
                head.next = head;
                if (isDouble) head.prev = head;
            }
            return;
        }
        Node<T> current = head;
        while (current.next != null && current.next != head) current = current.next;
        current.next = newNode;
        if (isDouble) newNode.prev = current;
        if (isCircular) newNode.next = head;
    }

    //Funcion de eliminar
    public boolean delete(T data) {
        if (head == null) return false;
        Node<T> current = head;
        Node<T> previous = null;

        do {
            if (String.valueOf(current.data).equals(String.valueOf(data))) {
                if (current == head) {
                    if (head.next == null || head.next == head) {
                        head = null;
                        return true;
                    }
                    head = head.next;
                    if (isDouble) head.prev = null;
                    if (isCircular) {
                        Node<T> last = head;
                        while (last.next != head && last.next != null) last = last.next;
                        last.next = head;
                        if (isDouble) head.prev = last;
                    }
                } else {
                    previous.next = current.next;
                    if (isDouble && current.next != null) current.next.prev = previous;
                }
                return true;
            }
            previous = current;
            current = current.next;
        } while (current != head && current != null);

        return false;
    }

    //Funcion de eliminar el primer dato
    public T deleteFromBeginning() {
        if (head == null) return null;
        T data = head.data;
        delete(data);
        return data;
    }

    public T getFirst() {
        return (head != null) ? head.data : null;
    }

    //Funcion de busquedas
    public boolean search(T data) {
        Node<T> current = head;
        if (current == null) return false;
        do {
            if (String.valueOf(current.data).equals(String.valueOf(data))) return true;
            current = current.next;
        } while (current != null && current != head);
        return false;
    }

    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public String toString() {
        if (head == null) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        do {
            sb.append(current.data);
            if (current.next != null && current.next != head) sb.append(", ");
            current = current.next;
        } while (current != null && current != head);
        sb.append("]");
        return sb.toString();
    }
}
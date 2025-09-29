//Las colas son listas que funcionan mediante el sistema FIFO
//First In First Out, donde lo nuevo se ingresa en primer lugar y lo que elimines sera lo primero en la lista.

public class Cola<T> {
    private LinkedList<T> lista;

    public Cola() {
        lista = new LinkedList<>(LinkedList.ListType.SIMPLE);
    }

    // inserta al final para comportamiento FIFO
    public void enqueue(T dato) {
        lista.insert(dato); 
    }

// elimina del inicio
    public T dequeue() {
        return lista.deleteFromBeginning();
    }

    public T peek() {
        return lista.getFirst();
    }

    public boolean isEmpty() {
        return lista.isEmpty();
    }

    @Override
    public String toString() {
        return lista.toString();
    }
}
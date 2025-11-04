public interface Queue<T> {
void enqueue(T item);
    T dequeue();
    boolean isEmpty();
    boolean isFull();
    int size();
    void reverse(); // Método para invertir la cola
}
public class ArrayQueue<T> implements Queue<T> {
    private T[] data;
    private int front;
    private int rear;
    private int capacity;
    private int size;

    @SuppressWarnings("unchecked")
    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        data = (T[]) new Object[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (isFull()) {
            System.out.println("ESTA LLENA LA COLA");
        }
        rear = (rear + 1) % capacity;
        data[rear] = item;
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            System.out.println("LA COLA ESTA VACIA");
            return null;
        }
        T item = data[front];
        front = (front + 1) % capacity;
        size--;
        return item;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }

    @Override
    public int size() {
        return size;
    }

     @Override
    public void reverse() {
        if (!isEmpty()) {
            T frontElement = dequeue(); // Saca el elemento del frente
            reverse(); // Llama recursivamente para invertir el resto
            enqueue(frontElement); // Encola el elemento al final
        }
        // Caso base: si está vacía, no hace nada
    }

        @Override
public String toString() {
    String result = "[";  // Inicia la cadena
    for (int i = 0; i < size; i++) {
        int index = (front + i) % capacity;
        result += data[index];  // Concatena el elemento
        if (i < size - 1) result += ", "; // Agrega coma si no es el último
    }
    result += "]";  // Cierra la cadena
    return result;
}

    
}

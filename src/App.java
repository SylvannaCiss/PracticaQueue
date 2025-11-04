public class App {
    public static void main(String[] args) throws Exception {
       Queue<Customer> queue = new ArrayQueue<>(10);
        
        queue.enqueue(new Customer(1, "Ana"));
        queue.enqueue(new Customer(2, "Luis"));
        queue.enqueue(new Customer(3, "Maya"));
        System.out.println("Antes de invertir:");
        System.out.println(queue);
        int before = queue.size();
        System.out.println("Elementos originales= " + before);
        queue.reverse();
        System.out.println("Después de invertir:");
        System.out.println(queue);
        int after = queue.size();
        System.out.println("Elementos modificadosS= " + after);
    
    }
}
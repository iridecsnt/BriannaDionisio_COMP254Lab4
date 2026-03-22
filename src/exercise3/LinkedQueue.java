package exercise3;

public class LinkedQueue<E> {
    

    private SinglyLinkedList<E> list = new SinglyLinkedList<>();

    public LinkedQueue() { } 


    public int size() { return list.size(); }
    public boolean isEmpty() { return list.isEmpty(); }
    
    public E first() { return list.first(); }


    public void enqueue(E element) { 
        list.addLast(element); 
    }
    
    public E dequeue() { 
        return list.removeFirst(); 
    }


    public void concatenate(LinkedQueue<E> Q2) {

        this.list.attach(Q2.list); 
    }


    public static void main(String[] args) {
    
        LinkedQueue<String> Q1 = new LinkedQueue<>();
        LinkedQueue<String> Q2 = new LinkedQueue<>();
        
        Q1.enqueue("First");
        Q1.enqueue("Second");
        
        Q2.enqueue("Third");
        Q2.enqueue("Fourth");
        
        System.out.println("Before concatenation:");
        System.out.println("Q1 size: " + Q1.size() + " | Q2 size: " + Q2.size());
        
   
        Q1.concatenate(Q2);
        
        System.out.println("\nAfter concatenation:");
        System.out.println("Q1 size: " + Q1.size() + " (Should be 4)");
        System.out.println("Q2 size: " + Q2.size() + " (Should be 0)");
        
        System.out.println("\nDequeuing all items from Q1 to verify order:");
        while (!Q1.isEmpty()) {
            System.out.println(Q1.dequeue()); 
        }
    }
}
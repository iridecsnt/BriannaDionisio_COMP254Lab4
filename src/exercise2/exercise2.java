package exercise2;

public class exercise2 {

    public static <E> void transfer(Stack<E> S, Stack<E> T) {
        while (!S.isEmpty()) { 
            T.push(S.pop()); 
        }
    }

    public static void main(String[] args) {
        Stack<Integer> S = new ArrayStack<>(); 
        Stack<Integer> T = new ArrayStack<>();
        
        S.push(1); // Bottom of S
        S.push(2);
        S.push(3); // Top of S
        
        System.out.println("Transferring elements...");
        transfer(S, T);
        
        // Since 1 was at the bottom of S, it should now be at the top of T
        System.out.println("Top element of T (should be 1): " + T.top()); 
    }
}
package exercise1;

public class exercise1 {

    public static <E> int indexOf(PositionalList<E> list, Position<E> p) {
        Position<E> cursor = list.first(); 
        int index = 0; 
        
        while (cursor != null) {
            if (cursor == p) {
                return index; 
            }
            cursor = list.after(cursor);
            index++;
        }
        
        return -1; // Return -1 if the position is not in the list
    }

    public static void main(String[] args) {

        PositionalList<String> list = new LinkedPositionalList<>();
        
        // Adding elements and saving their positions to test
        Position<String> p0 = list.addLast("Pineapple");
        Position<String> p1 = list.addLast("Banana");
        Position<String> p2 = list.addLast("Orange");
        
        System.out.println("Testing indexOf method:");
        
        // Should print 0
        System.out.println("Index of Pineapple (p0): " + indexOf(list, p0)); 
        
        // Should print 2
        System.out.println("Index of Orange (p2): " + indexOf(list, p2)); 
    }
}
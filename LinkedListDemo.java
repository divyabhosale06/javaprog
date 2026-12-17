import java.util.*;

class LinkedListDemo {
    public static void main(String args[]) {
        LinkedList<String> l1 = new LinkedList<>();
        
        l1.add("Item2");
        l1.add("Item3");
        l1.add("Item4");
        l1.add("Item5");
        l1.addFirst("Item0");
        l1.addLast("Item6");
        l1.add(1, "Item1");
        System.out.println(l1);

        l1.remove("Item6");
        System.out.println(l1);

        l1.removeLast();
        System.out.println(l1);

        System.out.println("updating LinkedList Items");
        l1.set(0, "Red");
        l1.set(1, "Blue");
        l1.set(2, "Green");
        l1.set(3, "Yellow");
        l1.set(4, "purple");
        System.out.println(l1);
    }
}


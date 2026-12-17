import java.util.*;
public class Collection {
    public static void main(String args[]){
        List l1=new ArrayList();
        List<String> l2=new ArrayList<String>();
        l1.add(10);
        l1.add(20);
        l2.add("Btech");
        l2.add("Smart");
        l2.add("class");
       l1.addAll(l2);
System.out.println("elements of l1:"+l1);
System.out.println("search for Btech:"+l1.contains("Btech"));
System.out.println("Search for l2 in l1:"+l1.containsAll(l2));
System.out.println("check whether l1 and l2 are equal :"+l1.equals(l2));
System.out.println("check is l1 empty:"+l1.isEmpty());// used for empty the list
System.out.println("size of l1:"+l1.size());
System.out.println("hashcode os l1:"+l1.hashCode());
l1.remove(0);
System.out.println(l1);
l1.retainAll(l2);
System.out.println(l1);
l1.removeAll(l2);
System.out.println(l1);
l2.clear();
System.out.println(l2);

    }
    
}


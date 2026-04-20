import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo2{
  public static void main(String[] args){
      LinkedList<Integer> ll=new LinkedList<>();
      ll.addFirst(1);
      ll.addFirst(2);
      ll.addLast(5);
      System.out.println(ll);
      ll.add(6);
       System.out.println(ll.getFirst());
       System.out.println(ll.getLast());
      System.out.println(ll.removeFirst());
      System.out.println(ll.removeLast());
  System.out.println(ll);
     
        System.out.println(ll);
     
        System.out.println(ll);
        System.out.println(ll.get(1));


  }
}
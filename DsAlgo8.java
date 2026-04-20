import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo8{
  public static void main(String[] args){
   PriorityQueue<Integer> pq=new PriorityQueue<>();
   pq.offer(1);
   pq.offer(2);
   pq.offer(3);
   //gets top most min elment in the queue
   System.out.println(pq.peek());
   System.out.println(pq.poll());
    System.out.println(pq.isEmpty());
      System.out.println(pq.peek());
  }
}
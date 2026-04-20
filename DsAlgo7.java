import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo7{
  public static void main(String[] args){
   ArrayDeque<Integer> dq=new ArrayDeque<>();
   dq.offer(1);
   dq.offer(2);
   dq.offer(4);
   System.out.println(dq);
   dq.offerFirst(4);
   dq.offerLast(6);
   System.out.println(dq);
   System.out.println(dq.pollFirst());
   System.out.println(dq.poll());
   System.out.println(dq.pollLast());
   System.out.println(dq.peek());
   System.out.println(dq.peekFirst());
   System.out.println(dq.peekLast());
  }
}
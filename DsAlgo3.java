import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo3{
  public static void main(String[] args){
      Stack<Integer> st=new Stack<>();
      st.push(2);
      st.push(4);
      st.push(6);
      System.out.println(st.peek());
      st.pop();
      System.out.println(st.peek());
      System.out.println(st.isEmpty());
      System.out.println(st.size());
      System.out.println(st);


  }
}
import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo6{
  public static void main(String[] args){
    TreeSet<Integer> ts=new TreeSet<>();
    ts.add(1);
    ts.add(2);
    ts.add(1);
    ts.add(-1);
    for(Integer num:ts){
      System.out.println(num);
    }
    System.out.println(ts.ceiling(0));
    System.out.println(ts.floor(0));
  }
}
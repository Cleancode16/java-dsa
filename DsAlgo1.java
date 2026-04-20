import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo1{
  public static void main(String[] args){
      ArrayList<Integer> ls=new ArrayList<>();
      ls.add(1);
      ls.add(4);
      System.out.println(ls);
      ls.add(1,8);
      System.out.println(ls);
      System.out.println(ls.contains(4));
      System.out.println(ls.size());
      System.out.println(ls.get(1));
      System.out.println(ls.remove(1));
      ls.clear();
      System.out.println(ls);
  }
}
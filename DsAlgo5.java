import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo5{
  public static void main(String[] args){
    HashSet<Integer> hs=new HashSet<>();
        HashSet<Integer> hs1=new HashSet<>();

    hs.add(1);
    hs.add(2);
    hs.add(3);
    hs.add(1);
    System.out.println(hs);
    hs.remove(1);
    System.out.println(hs.contains(2));
    System.out.println(hs.equals(hs1));
  }
}
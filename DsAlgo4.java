import java.util.*;
// import java.util.Collection;
// import java.util.List;
public class DsAlgo4{
  public static void main(String[] args){
    Vector<Integer> vec=new Vector<>();
    vec.add(2);
    vec.add(2);
     vec.add(2);
    for(int i=0;i<vec.size();i++){
      vec.set(i,4);
    }

    for(int i=0;i<vec.size();i++){
     System.out.println(vec.get(i));
    }
  }
}
import java.util.*;
 class Person{
  public Integer num;
  public String person;
  Person(int num,String person){
    this.num=num;
    this.person=person;
  }
 }
 public class Custome{
  public static void main(String[] args){
    Person obj1=new Person(20,"Bharath");
    System.out.println(obj1.num);
  }
 }
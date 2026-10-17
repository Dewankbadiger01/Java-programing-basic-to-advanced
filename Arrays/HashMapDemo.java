import java.util.*;
public class HashMapDemo {
    public static void main(String[] args){
        HashMap<Integer,String> Map= new HashMap<>();
        Map.put(101,"dewank");
        Map.put(102,"Ruchita");
        Map.put(103,"Sakshi");
        Map.put(104,"Bhumika");
         System.out.println(Map);
         System.out.println(Map.get(102));
         System.out.println(Map.containsKey(101));
         System.out.println(Map.size());

    }
}
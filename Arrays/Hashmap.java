/*
Create an ArrayList<Integer> containing 10, 20, 30, 40, 50.
- Print all numbers.
- Change 30 to 35.
- Remove 10.
- Print the final list. */
import java.util.*;
public class Hashmap {
    public static void main(String[] args){
        ArrayList<Integer> number= new ArrayList<>();
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(40);
        System.out.println(number);
        number.set(2,90);
        number.remove(Integer.valueOf(10));
        System.out.println(number);

    }
}
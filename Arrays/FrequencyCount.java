import java.util.*; 

public class FrequencyCount { 
    public static void main(String[] args) { 
        int[] arr = {5, 5, 10, 10, 10, 20}; 
        HashMap<Integer, Integer> frequency = new HashMap<>(); 
        
        for (int num : arr) { 
            frequency.put(num, frequency.getOrDefault(num, 0) + 1); 
        } 
        for(Map.Entry<Integer,Integer> entry : frequency.entrySet())
        
        System.out.println("Number :"+entry.getKey()+"->frequcy:"+entry.getValue()); 
    } 
}

import java.util.HashMap;

public class Day1HashMap {
    public static void main(String[] args) {
        HashMap<Integer,Integer>Map=new HashMap<>();
        Map.put(520, 1);
        Map.put(521, 2);
        Map.put(522, 3);
        Map.put(523, 4);
        System.out.println("The size of the map is " +Map.size());
        System.out.println(Map.containsKey(534));
        System.out.println(Map.containsKey(523));
        System.out.println(Map.get(520));
        System.out.println(Map.get(523));
        System.out.println(Map.remove(522));
        for(int ele:Map){
            
        }

    }
}

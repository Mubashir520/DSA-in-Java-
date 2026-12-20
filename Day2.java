import java.util.HashMap;

public class Day2 {
    public static void main(String[] args) {
        HashMap<String,Integer>map=new HashMap<>();
        map.put("Mubashir", 520);
        map.put("Saqlain asgher", 503);
        map.put("Nammra", 550);
        map.put("Noor fatima", 542);
        map.put("Fahad", 501);
        System.out.println("the size is "+map.size());
       for(String key:map.keySet()){
        System.out.println((key)+" "+map.get(key));
       }
   
    }
}

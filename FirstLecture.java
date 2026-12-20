import java.util.HashMap;

public class FirstLecture {
    public static void main(String[] args) {
        HashMap<String,Integer>Map=new HashMap<>();
        Map.put("Mubashir",22);
        Map.put("Hassan", 5);
        Map.put("Raghav", 25);
        Map.put("Muzammal", 21);
        Map.put("Mudasser", 34);
        Map.put("Steve smith", 37);
       System.out.println(Map+" "+Map.size());
        System.out.println(Map.get("Mubashir"));
        System.out.println(Map.get("Mubashir"));
        System.out.println(Map.remove("Mubashir"));
        System.out.println(Map.size());
        System.out.println(Map);
        Map.replace("Abdul waheed", 37);
        System.out.println(Map);
    }
}

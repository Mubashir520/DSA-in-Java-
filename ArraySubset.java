import java.util.HashMap;

public class ArraySubset {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        HashMap<Integer, Integer> map1 = new HashMap<>();

        int[] a = {11, 1, 7,13, 21, 3, 7, 3};
        int[] b = {11, 3, 7, 1, 7};

        System.out.println(boolen(a, b, map, map1));
    }

    public static boolean boolen(int[] a, int[] b, HashMap<Integer, Integer> map, HashMap<Integer, Integer> map1) {
        for (int i = 0; i < a.length; i++) {
            if (map.containsKey(a[i])) {
                int freq1 = map.get(a[i]);   
                map.put(a[i], freq1 + 1);
            }
            else map.put(a[i], 1);
        }
        for (int i = 0; i < b.length; i++) {
            if (map1.containsKey(b[i])) {
                int freq = map1.get(b[i]);  
                map1.put(b[i], freq + 1);
            }
            else map1.put(b[i], 1);
        }
       for(int ele:map1.keySet()){
        int freq=map1.get(ele);
        if(!map.containsKey(ele)|| map.get(ele)<freq)
            return false;
       }
       return true;
    }
}
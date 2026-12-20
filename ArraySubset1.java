import java.util.HashMap;

public class ArraySubset1 {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] arr = { 11, 7, 1, 13, 21, 3, 7, 3 };
        int[] arr1 = { 11, 3, 7, 1, 7, 8 };
        System.out.println(boolen(arr, arr1, map));
    }

    public static boolean boolen(int[] arr, int[] arr1, HashMap<Integer, Integer> map) {
        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(arr[i])) {
                int freq = map.get(arr[i]);
                map.put(arr[i], freq + 1);
            } else
                map.put(arr[i], 1);
        }
        for (int i = 0; i < arr1.length; i++) {
            if (map.containsKey(arr1[i])) {
                int freq = map.getOrDefault(arr1[i], 0);
                if (freq <= 0)
                    return false;
                map.put(arr1[i], freq - 1);
            } else
                return false;
        }
        return true;
    }
}

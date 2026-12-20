import java.util.ArrayList;
import java.util.HashMap;

public class Numberofoccurrence {
    public static void main(String[] args) {
        ArrayList<Integer>arr1=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        int [] arr={1, 1, 2, 2, 2, 2, 3};
        int target=2;
        System.out.println(countFreq(arr, target,map));
    }
   public static  int countFreq(int[] arr, int target,HashMap<Integer,Integer>map) {
       
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                if(map.containsKey(arr[i])){
                    int freq=map.get(arr[i]);
                    map.put(arr[i],freq+1);
                }
            }
        }
        return map;
    }
}




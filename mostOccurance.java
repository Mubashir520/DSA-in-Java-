import java.util.HashMap;

public class mostOccurance {
    public static void main(String[] args) {
       int [] arr = {3, 1, 2, 2, 1, 2, 3, 3};
       int  k = 4;
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int i=0;i<arr.length;i++){
        if(map.containsKey(arr[i])){
            int freq=map.get(arr[i]);
            map.put(arr[i], freq+1);
        }
        else map.put(arr[i], 1);
       }
       int count=0;
       for(int ele:map.keySet()){
        if(map.get(ele)>arr.length/k){
            count++;
        }
       }
       System.out.println(count);
    }
}

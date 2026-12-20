import java.util.Arrays;
import java.util.HashMap;

public class MajorityElement {
    public static void main(String[] args) {
        HashMap<Integer,Integer>map=new HashMap<>();
        
        int [] arr={1, 1, 2, 1, 3, 5, 1};
        System.out.println(boolen(arr,map));
    }
    public static int boolen(int [] arr,HashMap<Integer,Integer>map){
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                int freq=map.get(arr[i]);
                map.put(arr[i], freq+1);
            }
            else map.put(arr[i], 1);
        }
        int maxfreq=0;
        int ans=-1;
        for(int ele:map.keySet()){
            int freq=map.get(ele);
            if(freq>maxfreq){
                maxfreq=freq;
                ans=ele;
            }
        }
        if(maxfreq>n/2){
            return ans;
        }
        return -1;
    }
}

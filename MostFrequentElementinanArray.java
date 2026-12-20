import java.util.HashMap;

public class MostFrequentElementinanArray {
    
    public static void main(String[] args) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int [] arr={1, 2, 2, 2, 4, 1};
       System.out.println(freq(map,arr));
       
    }
   public static int freq(HashMap<Integer,Integer>map,int [] arr){
       
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                int n=arr[i];
                int freq1=map.get(arr[i]);
                map.put(arr[i], freq1+1);
            }
            else map.put(arr[i],1);
        }
        int maxfreq=0;
        for(int key:map.keySet()){
            if(map.get(key)>maxfreq){
                maxfreq=map.get(key);
            }
        }
        return maxfreq;
    }
    
}

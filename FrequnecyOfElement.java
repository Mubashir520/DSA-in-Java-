import java.util.HashMap;

public class FrequnecyOfElement {
    public static void main(String[] args) {
        int [] arr={3, 0, 0, 3, 8};
         HashMap<Integer,Integer>map=new HashMap<>();
         for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                
                int freq1=map.get(arr[i]);
                map.put(arr[i], freq1+1);
            }
            else map.put(arr[i],1);
        }
        int maxfreq=0;
        int reuslt=0;
        int greater=0;
        for(int ele:map.keySet()){
            
          if(map.get(ele)>maxfreq){
           if(ele>greater){
            greater=ele;
            maxfreq=map.get(ele);
           }
          }
         
        }
       System.out.println(greater+" "+maxfreq);
        // int key1=0;
        // int maxfreq=0;
        // int result=-1;
        // for(int key:map.keySet()){
        //     if(map.get(key)>maxfreq){
        //         maxfreq=map.get(key);
        //         result=key;
        //         if(key>key1){
        //             key1=key;
        //         }
        //     }
        // }
    }
}

import java.util.ArrayList;
import java.util.HashMap;

public class WinnerOfElection {
    public static void main(String[] args) {
        ArrayList<String>arr=new ArrayList<>();
        HashMap<String,Integer>map=new HashMap<>();
        String [] a= {"john", "johnny", "jackie", "johnny", "john", "jackie", "jamie", "jamie", "john", "johnny", "jamie", "johnny", "john"};
       for(int i=0;i<a.length;i++){
       String s=a[i];
       if(map.containsKey(s)){
        int freq=map.get(s);
        map.put(s, freq+1);
       }
       else map.put(s, 1);
       }
      int freq=0;
       for(String ele:map.keySet()){
      String x=ele;
        if((int)map.get(ele)>freq && x.compareTo(ele)){
            freq=(int)map.get(ele);
            arr.add(map.containsKey(ele),freq);
        }
       }
    return arr;
    }
}

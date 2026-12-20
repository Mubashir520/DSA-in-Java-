package HashSet;
import java.util.HashSet;

public class TwoSum {
    public static void main(String[] args) {
        int [] arr={1,3,-1,8,4,2};
        HashSet<Integer>set=new HashSet<>();
        int n=arr.length;
        int target=5;
        int t=0;
        for(int i=0;i<n;i++){
            t=target-arr[i];
            
            if(set.contains(t)){
              System.out.println(arr[i]+t);
              break;
            }
            else{
                set.add(arr[i]);
            }
        }
        // System.out.println(set.size());
        System.out.println(set);
    }
}

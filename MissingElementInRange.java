
import java.util.ArrayList;
import java.util.HashSet;

public class MissingElementInRange {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        ArrayList<Integer>a=new ArrayList<>();
        int [] arr={10, 12, 11, 15};
        int low=10;
        int high=15;
        int n=arr.length;
        for(int i=0;i<n;i++){
            set.add(arr[i]);
        }
       for(int i=low;i<=high;i++){
        if(!set.contains(i)){
            a.add(i);
        }
    }
    for(int i=0;i<a.size();i++){
        System.out.print(a.get(i));
    }
}
}

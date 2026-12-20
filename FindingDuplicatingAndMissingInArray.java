import java.util.ArrayList;
import java.util.HashSet;

public class FindingDuplicatingAndMissingInArray {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        ArrayList<Integer>a=new ArrayList<>();
        int [] arr={4, 3, 6, 2, 1, 1};
        int duplicate=0;
        int missing=0;
        int n=arr.length;
       for(int ele:arr){
        if(set.contains(ele)){
            duplicate=ele;
        }
        else{
            set.add(ele);
        }
       }
       System.out.println(set);
       for(int i=1;i<=n;i++){
        if(!set.contains(i)){
            missing=i;
            break;
        }
       }
       a.add(duplicate);
       a.add(missing);
       for(int i=0;i<a.size();i++){
        System.out.print(a.get(i)+" ");
       }
    }
}

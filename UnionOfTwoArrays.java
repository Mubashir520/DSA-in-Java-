import java.util.ArrayList;
import java.util.HashSet;

public class UnionOfTwoArrays {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        ArrayList<Integer>a=new ArrayList<>();
        int arr []= {1, 2, 3, 2, 1};
        int arr1 []={3, 2, 2, 3, 3, 2,4,5,6,7};
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        for(int i=0;i<arr1.length;i++){
            if(!set.contains(arr1[i])){
                set.add(arr1[i]);
            }
           
        }
        System.out.println(set);
    }
}

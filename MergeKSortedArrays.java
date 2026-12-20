import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class MergeKSortedArrays {
    public static void main(String[] args) {
        int [] [] arr={{1, 3, 5, 7},{2, 4, 6, 8},{0, 9, 10, 11}};
        System.out.println(arr.length);
        System.out.println(arr[0].length);
        ArrayList<Integer>a=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                a.add(arr[i][j]);
            }
        }
      Collection.sort(a);
      System.out.println(a);

    }
}

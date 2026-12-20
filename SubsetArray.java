import java.util.Arrays;
import java.util.HashSet;

public class SubsetArray {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        
        int [] arr={11, 7, 1, 13, 21, 3, 7, 3};
        int [] arr1={11, 3, 7, 1, 7};
        Arrays.sort(arr);
        Arrays.sort(arr1);
        int i=0;
        int j=0;
        while(i<arr.length && j<arr1.length){
            if(arr[i]==arr1[j]){
                i++;
                j++;
            }
            else if(arr[i]<arr1[j]){
                i++;
            }
            else{
                return false;
            }
        }
        return j==arr1.length;
    }
}

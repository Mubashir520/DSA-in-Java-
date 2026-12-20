import java.util.ArrayList;

public class CombineTwoSortedArray {
    public static void main(String[] args) {
        int [] arr={1, 4, 8, 10, 12};
        int [] arr1={5, 7, 11, 15, 17};
        int i=0;
        int j=0;
        ArrayList<Integer>a=new ArrayList<>();
        while(i<arr.length && j<arr1.length){
           if(arr1[j]<arr[i]){
            a.add(arr1[j]);
            j++;
           }
           else{
            a.add(arr[i]);
            i++;
           }
        }
        while(i<arr.length){
            a.add(arr[i]);
            i++;
        }
        while(j<arr1.length){
            a.add(arr1[j]);
            j++;
        }
        System.out.println(a);
       int k=6;
       int count=0;
       i=0;
       while(i<k){
        count=a.get(i);
        i++;
       }
System.out.println(count);
    }
}

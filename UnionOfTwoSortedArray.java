import java.util.ArrayList;

public class UnionOfTwoSortedArray {
    public static void main(String[] args) {
        ArrayList<Integer>arr=new ArrayList<>();
        int [] arr1={1, 2, 3, 4, 5};
        int [] arr2={1, 2, 3, 6, 7};
        int i=0;
        int j=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]==arr2[j]){
                arr.add(arr1[i]);
                i++;
                j++;
            }
            else if(arr1[i]<arr2[j]){
                arr.add(arr1[i]);
                i++;
            }
            else{
                arr.add(arr2[j]);
                j++;
            }
        }
        while(j<arr2.length){
            arr.add(arr2[j]);
            j++;
        }
        System.out.println(arr);
        System.out.println(i+" "+j);
    }
}

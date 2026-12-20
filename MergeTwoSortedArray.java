import java.util.ArrayList;

public class MergeTwoSortedArray {
    public static void main(String[] args) {
        int [] arr={-5, 3, 6, 12, 15};
        int [] arr1={-12, -10, -6, -3, 4};
        ArrayList<Integer>ans=new ArrayList<>();
        int i=0;
        int j=0;
        while(i<arr.length && j<arr1.length){
            if(arr[i]<arr1[j]){
                ans.add(arr[i]);
                i++;
            }
            else{
                ans.add(arr1[j]);
                j++;
            }
        }
        while(i<arr.length){
            ans.add(arr[i]);
            i++;
        }
        while(j<arr1.length){
            ans.add(arr1[j]);
            j++;
        }
        System.out.println(ans);
   int n=ans.size();
//    if(n%2==1){
//     System.out.println((ans.get(n)+1)/2);
//    }
//    else{
//     System.out.println((ans.get(n))+((ans.get(n)+1)/2)/2);
//    }
    }
}

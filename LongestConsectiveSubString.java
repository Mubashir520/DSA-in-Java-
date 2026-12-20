import java.util.ArrayList;
import java.util.Arrays;

public class LongestConsectiveSubString {
    public static void main(String[] args) {
        int [] arr={15, 13, 12, 14, 11, 10, 9};
        ArrayList<Integer>arr1=new ArrayList<>();
    
        // if(arr1.con)
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            if(!arr1.contains(arr[i])){
                arr1.add(arr[i]);
            }
        }
        System.out.println(arr1);
        System.out.println(arr1.get(0));
        // int count=0;
        // for(int i=0;i<arr1.size();i++){
        //    System.out.println(arr1.get(i)+" "+i);
        // }
        
        // for(int i=0;i<arr.length;i++){
        //      System.out.print(arr[i]+" ");
        // }
    //    int count=0;
    //    for(int i=0;i<arr.length;i++){
    //     if(arr[i]==i+1){
    //         count++;
    //     }
    //    }
    //    System.out.println(count);
    }
}

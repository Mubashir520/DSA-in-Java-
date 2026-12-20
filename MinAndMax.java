import java.util.ArrayList;

public class MinAndMax {
    public static void main(String[] args) {
        ArrayList<Integer>arr1=new ArrayList<>();
        int [] arr={15, 4, 3, 5, 8, 6};
       int max=0;
      
       for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
       }
       System.out.println(max);
       arr1.add(max);
       int min=arr[0];
       for(int i=0;i<arr.length;i++){
        if(arr[i]<min){
            min=arr[i];
        }
       }
       System.out.println(min);
       arr1.add(min);
    }
}

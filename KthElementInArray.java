import java.util.ArrayList;

public class KthElementInArray {
    public static void main(String[] args) {
        int [] arr={2, 3, 6, 7, 9};
        int [] arr1={1, 4, 8, 10};
        int k=2;
        ArrayList<Integer>a=new ArrayList<>();
       System.out.println(element(arr,arr1,a,k));
    }
    public static int element(int [] arr,int [] arr1,ArrayList<Integer>a,int k){
        int i=0;
        int j=0;
        while(i<arr.length && j<arr1.length){
            if(arr[i]<arr1[j]){
                a.add(arr[i]);
                i++;
            }
            else{
                a.add(arr1[j]);
                j++;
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
        for( i=0;i<a.size();i++){
           if(a.get(i)==k){
            return a.get(i);
           }
        }
        return -1;
    }
}

import java.util.*;
public class Firstprogram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] arr={1,2,3,4,5,6,7,8,9,10};
        int n=arr.length;
        int target=8;
        int low=0;
        int high=n-1;
        int mid;
        while(low<=high){
            mid=low+(high-low)/2;
            if(arr[mid]==target){
                System.out.println("target found"+" "+arr[mid]+" "+target);
                return;
            }
            else if(arr[mid]>target){
               high=mid-1;
            }
            else{
              low=mid+1;
            }
        }
    }
}

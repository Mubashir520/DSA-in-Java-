import java.util.ArrayList;
import java.util.Arrays;

public class FirstAndLastOccurance {
    public static void main(String[] args) {
        int [] arr={5,7,7,8,8,10};
        int target=8;
        System.out.println(Arrays.toString(pairs(arr,target)));
    }
    public static int[] pairs(int [] arr,int target){
      
        int low=0;
        int high=arr.length-1;
        int mid=0;
        int ans=-1;
        while(low<=high){
            mid=low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                high=mid-1;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }

        }
        
     low=0;
         high=arr.length-1;
     mid=0;
        int ans1=-1;
        while(low<=high){
            mid=low+(high-low)/2;
            if(arr[mid]==target){
                ans1=mid;
                low=mid+1;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }

        }
        if(ans==-1) return new int[]{-1,-1};
        return new int[]{ans,ans1};
    }
}

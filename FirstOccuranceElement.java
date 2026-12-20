import java.util.*;
public class FirstOccuranceElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int []arr={1,1,1,1,2,3,4,5,5,5,6,6,7,8,9};
        int n=arr.length;
        int target=6;
        int index=-1;
        int index2=-2;
        int low=0;
        int high=n-1;
        int mid;
        while(low<=high){
            mid=low+(high-low)/2;
            if(arr[mid]==target){
                index=mid;
                high=mid-1;
            }
             else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
            //  System.out.print(index+" "+target);
        }
         System.out.print(index+" "+target);
        //   int n=arr.length;
        // int target=6;
        // int index=-1;
        // int index2=-2;
        int low1=0;
        int high1=n-1;
        // int mid;
            while(low1<=high1){
            mid=low1+(high1-low1)/2;
            if(arr[mid]==target){
                index2=mid;
                low1=mid+1;
            }
             else if(arr[mid]>target){
                high1=mid-1;
            }
            else{
                low1=mid+1;
            }
            //  System.out.print(index2+" "+target);
        }
        System.out.print(index2+" "+target);


        //    if(arr[mid]>target){
        //     high=mid-1;
        //    }
        //   else if(arr[mid]<target){
        //     low=mid+1;
        //   }
        //   else{
        //     index=mid;
        //     high=mid-1;
        //     // System.out.print(index+" "+target);
        //     // return;
        //   }
        }
        // System.out.print(index+" "+target);
        // System.out.println();
        // System.out.print(index2+" "+target);
    }



public class DescendingOrder {
    public static void main(String[] args) {
        int [] arr={8,7,6,5,4,3,2,1};
        int target=3;
        int n=arr.length;
        int low=0;
        int high=n-1;
        int mid;
        int index=-1;
        while(low<=high){
            mid=low+(high-low)/2;
            // System.out.println(mid);
            if(arr[mid]==target){
                System.out.println(arr[mid]); 
                return;
            }
             else if(arr[mid]>target){
                low =mid+1;
            }
            else{
                high=mid-1;
            }
            // if(index==1){
            //     System.out.println("found");
            //     break;
            // } 
            // else{
            //     System.out.println("not found");
            //     break;
            // }
        }
      
    }
}

public class Binarysearch {
    public static void main(String[] args) {
        int [] arr={3,6,8,12,14,17,25,29,31,36,42,47,53,55,62};
        int n=arr.length;
        int low=0;
        int high=n-1;
        int mid;
        int target=12;
        while(low<high){
            mid=low+(high-low)/2;
            if(arr[mid]==target){
                System.out.println("target is found"+"index is"+arr[]);
                break;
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

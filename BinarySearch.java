public class BinarySearch {
    public static void main(String[] args) {
        int [] arr={1,22,33,44,55,66,67,68,79,80};
        int target=79;
        System.out.print(found (arr,target));
    }
    public static int found(int [] arr,int target){
        int low=0;
        int high=arr.length-1;
        int mid=0;
        while(low<=high){
            mid=low+(high-low)/2;
            if(arr[mid]==target){
                return arr[mid];
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return -1;
    }
}



public class SearchInDescendingOrder {
    public static void main(String[] args) {
        int [] arr={10,9,8,7,6,5,4,3,2,1};
        int target=9;
        System.out.println(found(arr,target));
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
            else if(arr[mid]<target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return -1;
    }
}

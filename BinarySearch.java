
public class BinarySearch {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6,7,8,9,10};
        int target=9;
        System.out.println(exist(arr,target));
    }
    public static int exist(int [] arr,int target){
        int low=0;
        int high=arr.length;
        int mid=0;
        while(low<=high){
            mid=(high+low)/2;
            if(arr[mid]==target){
                return arr[mid];
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return -1;
    }
}

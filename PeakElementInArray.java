
public class PeakElementInArray {
    public static void main(String[] args) {
        int [] arr={-1,0,1,2,5,6,8,6,3};
        System.out.println(peek(arr));
    }
    public static int peek(int [] arr){
        int low=0;
        int high=arr.length-1;
        int mid=0;
        while(low<high){
            mid=low+(high-low)/2;
            if(arr[mid]>arr[mid+1]){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return arr[low];
    }
}

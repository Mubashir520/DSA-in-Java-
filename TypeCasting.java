public class TypeCasting {
    public static void main(String[] args) {
       int [] arr={1,2,3,4,5,6,7,8,6,4,2,1};
       int low=0;
       int high=arr.length-1;
       int peek=0;
       int mid=0;
       while(low<=high){
        mid=low+(high-low)/2;
        if(arr[mid]>arr[mid]-1 && arr[mid]>arr[mid+1]){
            peek=mid;
        }
        else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){
            low=mid+1;
        }
        else{
            high=mid-1;
        }
       }
       System.out.println(peek);
    }
}

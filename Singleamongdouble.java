public class Singleamongdouble {
    public static void main(String[] args) {
        int [] arr={1,1,2,2,3,3,4,5,5,6,6};
        int n=arr.length;
        int low=0;
        int high=n-1;
        int ans=-1;
        int mid=0;
        while(low<=high){
            mid=low+(high-low)/2;
            if(arr[mid]!=arr[mid-1] && arr[mid]!=arr[mid+1]){
                ans=arr[mid];
            }
            int first=mid;
            int second=mid;
            if(arr[mid]==arr[mid-1]){
                first=mid-1;
            }
            else{
                second=mid+1;
            }
            int firstoccurance=first-low;
            int secondoccurance=high-second;
            if(firstoccurance%2==0){
                low=second+1;
            }
            else{
                high=first-1;
            }
        }
        System.out.println(ans);
    }
}

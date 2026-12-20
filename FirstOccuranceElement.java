
public class FirstOccuranceElement {
    public static void main(String[] args) {
        int [] arr={1,1,2,2,3,4,4,5,5,5,6,7,8,9,10};
        int target=4;
        System.out.println(exist(arr,target));
    }
    public static int exist(int [] arr,int target){
        int low=0;
        int high=arr.length-1;
        int mid=0;
        int ans=-1;
        while(low<=high){
            mid=(high+low)/2;
            
            if(arr[mid]==target){
                ans=mid;
                high=mid-1;
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}

public class MountainPeak {
    public static void main(String[] args) {
     int [] arr={-3,-3,-2,-1,0,0,1,2,3,4,5,};
     int low=0;
     int n=arr.length;
     int high=n-1;
     int positive=0;
     int negative=0;

     int mid;
     while(low<=high){
        mid=low+(high-low)/2;
        if(arr[mid]>0){
            positive=mid;
            high=mid-1;
        }
        else{
            low=mid+1;
        }
        for(int i=)
     }

    }
}

public class cyclicSorting {
    public static void main(String[] args) {
        int [] arr={1,3,5,7,9,2,4,6,8,10};
        int n=arr.length;
        int i=0;
        while(i<n){
            if(arr[i]==i+1){
                i++;
            }
            else{
                int index=arr[i]-1;
                arr(arr,index,i);
            }
        }
        sort(arr);
    }
    public static void sort(int [] arr,int index,int i){
        int i=0;
        int j=i+1;
        while()
    }
}


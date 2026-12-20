public class majorityElement {
    public static void main(String[] args) {
        int [] arr={1, 1, 2, 1, 3, 5,1};
        int n=arr.length;
       int count=0;
     int val=arr[0];
     int i=0;
     while(i<n){
        if(arr[i]==val){
            count++;
        }
        else{
            count--;
        }
        i++;
     }
     System.out.println(count); 
}
}

public class LargestElementInArray {
    public static void main(String[] args) {
       int [] arr={1,3,4,2,6,5,8,7};
       int sum=0;
       int count=0;
       for(int i=0;i<arr.length;i++){
        sum=sum+arr[i];
        count++;
       }
       System.out.println(sum);
       int mean=sum/count;
       System.out.println("the mean is "+mean);
       
    }
}

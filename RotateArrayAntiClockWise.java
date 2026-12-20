public class RotateArrayAntiClockWise {
    public static void main(String[] args) {
        int [] [] arr={{0,1,2},{3,4,5},{6,7,8}};
        System.out.println(arr.length);
        System.out.println(arr[0].length);
       print(arr);
       for(int i=0;i<arr.length;i++){
        for(int j=0;j<=i;j++){
            int temp=arr[i][j];
            arr[i][j]=arr[j][i];
            arr[j][i]=temp;
        }
       }
       print(arr);
       for(int j=0;j<arr[0].length;j++){
        int j1=0;
        int j2=arr.length-1;
        while(j1<j2){
            int temp=arr[j1][j];
            arr[j1][j]=arr[j2][j];
            arr[j2][j]=temp;
            j1++;
            j2--;
        }
       }
       print(arr);
    }
    public static void print(int [][] arr){
        for(int [] a:arr){
            for(int ele:a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

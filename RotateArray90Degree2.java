public class RotateArray90Degree2 {
    public static void main(String[] args) {
        int [][] arr={{2,8,3,4},{7,2,1,6},{5,5,4,1},{3,1,8,4}};
        print(arr);
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<=i;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
            System.out.println();
        }
        print(arr);
        for(int i=0;i<arr.length;i++){
            int j1=0; int j2=arr[0].length-1;
            while(j1<j2){
               int temp=arr[i][j1];
               arr[i][j1]=arr[i][j2];
               arr[i][j2]=temp;
                j1++;
                j2--;
            }
        }
        System.out.println();
        print(arr);
    }
    public static void print(int[][] arr){
        for(int [] a:arr){
            for(int ele:a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        
    }
}

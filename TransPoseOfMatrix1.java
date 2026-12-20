import java.util.Arrays;

public class TransPoseOfMatrix1 {
    public static void main(String[] args) {
      int [][] arr={{1,6,8,3},{4,2,7,5}};
      System.out.println(Arrays.deepToString(arr));
    }
    public static int[][] print(int[][] arr){
        int r=arr.length;
        int c=arr[0].length;
       int [][] a=new int[r][c];
       for(int i=0;i<a.length;i++){
        for(int j=0;j<a[0].length;j++){
            a[j][i]=arr[i][j];
        }
       }
       return a;
    }
}

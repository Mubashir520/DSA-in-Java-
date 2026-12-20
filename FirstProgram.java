import java.util.Scanner;

public class FirstProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of rows :");
        int row=sc.nextInt();
         System.out.print("Enter the number of columns :");
         int columns=sc.nextInt();
         int [][] arr=new int[row][columns];
         for(int i=0;i<row;i++){
            for(int j=0;j<columns;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
         }
         
        // int [][] arr=new int[3][4];
        // System.out.println(arr.length);//it tells the number of rows in 2D array
        // System.out.println(arr[0].length);//it tells the number of columns in 2d array
        // for(int i=0;i<3;i++){
        //     for(int j=0;j<4;j++){
        //         System.out.print(arr[i][j]+" ");
        //     }
        //     System.out.println();
        // }
    }
}

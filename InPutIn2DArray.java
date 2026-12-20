import java.util.Scanner;

public class InPutIn2DArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of rows :");
        int row=sc.nextInt();
        System.out.print("Entet the number of columes :");
        int columns=sc.nextInt();
        int [][] arr=new int[row][columns];
       for(int i=0;i<row;i++){
        for(int j=0;j<columns;j++){
            arr[i][j]=sc.nextInt();
        }
        System.out.println();
       }
       for(int i=0;i<row;i++){
        for(int j=0;j<columns;j++){
           System.out.print(arr[i][j]+" ");
        }
        System.out.println();
       }
       
    }
}

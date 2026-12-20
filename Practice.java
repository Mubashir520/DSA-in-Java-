import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        // int [][] arr={{11,12,13,14,15},{16,17,18,19,20},{21,22,23,24,25},{26,27,28,29,30},{31,32,33,34,35}};
        // System.out.println(arr.length);//it prints the total row in the 2d array
        // System.out.println(arr[0].length);//it prints the total column in the 2d array
        // System.out.println(arr[2][1]);//output the value at row index 2 and the value at the column index 1 is display like 22
        // System.out.println(arr[arr.length-1][arr.length-1]);
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows :");
        int row=sc.nextInt();
        System.out.println("Enter the number of columns :");
        int column=sc.nextInt();
        int [][] arr=new int[row][column];
        System.out.println("Enter the elements you want to store in it...");
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
              System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    
    }
}

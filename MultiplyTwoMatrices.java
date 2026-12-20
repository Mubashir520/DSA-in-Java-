import java.util.ArrayList;

public class MultiplyTwoMatrices {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3, 4, 5 }, { 6, 7, 8, 9, 10 } };
        int[][] arr1 = { { 11, 12, 13, 14, 15 }, { 16, 17, 18, 19, 20 } };

        int n = arr.length;
        int[][] ans = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    ans[i][j] += (arr[i][k] * arr1[k][j]);
                }
            }
        }
        for (int[] a : ans) {
            for (int ele : a) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
}

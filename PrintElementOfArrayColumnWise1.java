public class PrintElementOfArrayColumnWise1 {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3, 4, 5 }, { 6, 7, 8, 9, 10 }, { 11, 12, 13, 14, 15 }, { 16, 17, 18, 19, 20 } };
        System.out.println(arr.length);// 4
        System.out.println(arr[0].length);// 5
        for (int j = 0; j < arr[0].length; j++) {
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println(arr.length);
        System.out.println(arr[0].length);
        // int [][] arr={{2,3,4},{1,2,3}};
        // System.out.println(arr.length);
        // System.out.println(arr[0].length);
        // for(int j=0;j<arr[0].length;j++){
        // for(int i=0;i<arr.length;i++){
        // System.out.print(arr[i][j]+" ");
        // }
        // System.out.println();
        // }
    }
}

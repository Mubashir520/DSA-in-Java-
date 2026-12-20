public class RotateBy90Degree1 {
    public static void main(String[] args) {
        int [][] arr={{2,8,3,4},{7,2,1,6},{5,5,4,1},{3,1,8,2}};
        System.out.println(arr.length);
        System.out.println(arr[0].length);
        print(arr);
        for(int j=0;j<arr[0].length;j++){
            for(int i=arr.length-1;i>=0;i--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
       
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

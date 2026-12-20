public class MaximumValueIn2DArray {
    public static void main(String[] args) {
        int [][] arr={{1,2,3},{4,8,6},{7,9,10}};
        int max=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                int num=arr[i][j];
                if(num>max){
                    max=num;
                }
            }
        }
        System.out.println(max);
    }
}

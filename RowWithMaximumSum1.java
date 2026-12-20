public class RowWithMaximumSum1 {
    public static void main(String[] args) {
        int [][] arr={{1,2,3},{4,8,6},{7,9,10}};
        int maxrow=0;
        int row=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<arr[0].length;j++){
                sum+=arr[i][j];
                if(sum>maxrow){
                    maxrow=sum;
                    row=i;
                }
            }
        }
        System.out.println(maxrow+" "+row);
    }
}

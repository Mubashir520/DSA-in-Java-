import java.util.ArrayList;

public class RowWithMaximumSum {
    public static void main(String[] args) {
        int [][]arr={{2,8,3,4,7},{7,2,1,6,3},{5,5,4,1,4},{3,1,8,2,6}};
        ArrayList<Integer>arr1=new ArrayList<>();
        int maxrow=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<arr[0].length;j++){
                sum+=arr[i][j];
                if(sum>maxrow){
                    maxrow=sum;
                }
            }
            
        }
       System.out.println(maxrow);
    }
}

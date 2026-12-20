import java.util.ArrayList;

public class SpiralMatrix {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };
        System.out.println(spirallyTraverse(arr));
    }
    public static  ArrayList<Integer> spirallyTraverse(int[][] arr) {
        ArrayList<Integer>ans=new ArrayList<>();
        int n=arr.length;
        int m=arr[0].length;
        int fr=0;
        int lr=n-1;
        int fc=0;
        int lc=m-1;
        while(fr<=lr && fc<=lc){
            for(int j=fc;j<=lc;j++){
                ans.add(arr[fr][j]);
            }
            fr++;
            if(fr>lr || fc>lc) break;
            for(int i=fr;i<=lr;i++){
                ans.add(arr[i][lc]);
            }
            lc--;
            if(fr>lr || fc>lc) break;
            for(int j=lc;j>=fc;j--){
                ans.add(arr[lr][j]);
            }
            lr--;
            if(fr>lr || fc>lc) break;
            for(int i=lr;i>=fr;i--){
                ans.add(arr[i][fc]);
            }
            fc++;
        }
        return ans;
    }
}

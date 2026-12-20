import java.util.ArrayList;
import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>>ans=new ArrayList<>();
        System.out.print("Enter the number of rows :");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            ArrayList<Integer>arr=new ArrayList<>();
            for(int j=0;j<=i;j++){
                arr.add(1);
            }
            ans.add(arr);
        }
        System.out.println();
        for(ArrayList<Integer> a:ans){
            for(int ele: a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    ans.get(i).set(j,1);
                }
                else{
                    int val=ans.get(i-1).get(j)+ans.get(i-1).get(j-1);
                    ans.get(i).set(j, val);
                }
            }
        }
        for(ArrayList<Integer> a:ans){
            for(int ele: a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}

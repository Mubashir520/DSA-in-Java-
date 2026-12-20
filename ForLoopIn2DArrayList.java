import java.util.ArrayList;

public class ForLoopIn2DArrayList {
    public static void main(String[] args) {
        ArrayList<Integer>a=new ArrayList<>();
        ArrayList<Integer>b=new ArrayList<>();
        ArrayList<Integer>c=new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        b.add(50);
        b.add(60);
        b.add(70);
        b.add(80);
        b.add(90);
        b.add(100);
        b.add(110);
        c.add(120);
        c.add(130);
        ArrayList<ArrayList<Integer>>arr=new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);
        // for(int i=0;i<arr.size();i++){
        //     for(int j=0;j<arr.get(i).size();j++){
        //         System.out.print(arr.get(i).get(j)+" ");
        //     }
        //     System.out.println();
        // }
        for(ArrayList<Integer> list:arr){
            for(int ele:list){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}

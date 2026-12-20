import java.util.ArrayList;

public class Practice2Darray {
    public static void main(String[] args) {
        ArrayList<Integer>a=new ArrayList<>();
        ArrayList<Integer>b=new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.add(5);
        b.add(6);
        b.add(7);
        b.add(8);
        b.add(9);
        b.add(10);
        b.add(11);
        ArrayList<Integer>c=new ArrayList<>();
        c.add(12);
        c.add(13);
        c.add(14);
        ArrayList<ArrayList<Integer>>arr=new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);
        for(int i=0;i<arr.size();i++){
            for(int j=0;j<arr.get(i).size();j++){
                System.out.print(arr.get(i).get(j)+" ");
            }
            System.out.println();
        }
        System.out.println();
        for(ArrayList<Integer> d:arr){
            for(int ele:d){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}

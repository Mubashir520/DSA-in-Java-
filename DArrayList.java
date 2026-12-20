import java.util.ArrayList;

public class DArrayList {
    public static void main(String[] args) {
        ArrayList<Integer>a=new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        ArrayList<Integer>b=new ArrayList<>();
        b.add(5);
        b.add(6);
        b.add(7);
        b.add(8);
        b.add(9);

        ArrayList<Integer>c=new ArrayList<>();
        c.add(10);
        c.add(11);
        c.add(12);
        ArrayList<Integer>d=new ArrayList<>();
        
        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);
        arr.add(d);
        System.out.println(arr.size());
       
        System.out.println(arr.get(4).set(0,1));
        System.out.println(arr);

        
    }
}

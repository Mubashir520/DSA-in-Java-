import java.util.HashSet;

public class ArraySubset {
    public static void main(String[] args) {
        
        int [] arr={11, 7, 1, 13, 21, 3, 7, 3};
        int [] arr1={11, 3, 7, 1, 7};
        System.out.print(print(arr,arr1));
    }
    public static boolean print(int [] a ,int [] b){
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<a.length;i++){
            set.add(a[i]);
        }
        for(int i=0;i<b.length;i++){
            if(!set.contains(b[i])){
                return false;
            }
           
        }
        return true;
    }
}

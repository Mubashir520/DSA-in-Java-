import java.util.HashSet;

public class SmallestPositiveMissing {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        int missing=0;
        int [] arr={2, -3, 4, 1, 1, 7};
        for(int ele:arr){
            set.add(ele);
        }
        System.out.println(set);
        for(int i=1;i<=arr.length;i++){
            if(!set.contains(i)){
                missing=i;
                break;
            }
        }
        System.out.println(missing);
    }
}

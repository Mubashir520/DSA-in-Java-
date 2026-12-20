import java.util.HashSet;

public class Day2InHashSet {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        set.add(1);
        set.add(34);
        set.add(54);
        set.add(78);
        set.add(98);
        set.add(101);
        set.add(130);
        set.add(45);
        System.out.println("The size of the set is " +set.size());
        System.out.println(set.contains(56));//56 is not in set so it gives reult in false 
        System.out.println(set.remove(54));//in remove it gives only answer in true or false or not print the value that it is removing 
        //for interation in set we use for-each loop (very important)
        System.out.println("For interation in set or map we use for-each loop");
        for(int ele:set){
           
            System.out.print(ele+" ");
        }
        // set.clear();//it is used to clear the hashset
        // set.clone();
       

        
        }
}

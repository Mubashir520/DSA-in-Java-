package HashSet;

//ordered hashset

import java.util.TreeSet;
import java.util.*;
public class OrderHashSet {
    public static void main(String[] args) {
        TreeSet<Integer>set=new TreeSet<>();
        set.add(10);
        set.add(1);
        set.add(23);
        set.add(21);
        set.add(12);
        set.add(65);
        set.add(2);
        set.add(3);
        set.add(9);
        System.out.println(set);//iss ma printing order vise yahi acsecding to descending order ma hoti hai 
    }
}

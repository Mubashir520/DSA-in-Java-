package HashSet;
import java.util.HashSet;
import java.util.*;
//Unordered set 
public class UnorderedHahset {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        //Methods we use in hash is...
        //1:- (set ki jagha ham koi b nai use kr skty hai )set.add() isss sy ham hashset ma value ko store krty hai 
        //very important concept agr to hashset ma phely hi value exist krti hai aur same value ham phir sy insert krna chahy ham to add kr dy gy lkn hashset ma duplicate element store nahi hota for example aik hashset hai 1 2 3 4 5 6 7 
        //aur agr ma likhu set.add(3) error to nai aay ga lkn jab ham print kry ga output 1 2 3 4 5 6 7 output phely hi wali rhy gi 
        //2:- set.size() it will print the size of the hashset
        //3:- set.remove() it will remove the value from the hashset but give reusult in true or false like if the value that it is removing from hashset is present it will first remove that value and will print true and if the value that we want to remove from the hashset is not present it will print false as a result
        //4:- set.contains() iss ko ham searching ka lia use krty hai ka kiya yaa element hashset ma exist b krta hai ? agr to krta hai yaa hamhy true ma result dy ga agr to nai krta ya hamhy fasle ma result dy ga
        //set.clear() iss ko hum hashset ko completly remove krny ka lia use krty hai 
        set.add(-456);
        set.add(-1);
        set.add(0);
     set.add(1);
     set.add(2);
     set.add(3);
     set.add(4);
     set.add(5);
     set.add(6);
     set.add(7);
     set.add(8);
     System.out.println(set);
     System.out.println(set.size());
     System.out.println(set.remove(-2));
     System.out.println(set.remove(-1));
     System.out.println(set);

    }
}

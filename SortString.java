import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class SortString {
    public static void main(String[] args) {
        String s1="geeks";
        String s2="kseeg";
        
       
        System.out.println(areAnagrams(s1,s2));
    }
    public static boolean areAnagrams(String s1,String s2){
        if(s1.length()!=s2.length()) return false;
        char [] arr=s1.toCharArray();
        char [] arr1=s2.toCharArray();
        Arrays.sort(arr);
        Arrays.sort(arr1);
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=arr1[i]) return false;
        }
        return true;
    }
}

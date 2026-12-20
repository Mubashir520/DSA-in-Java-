import java.util.HashMap;

public class ValidAnagram {
    public static void main(String[] args) {
        HashMap<Character,Integer>Map1=new HashMap<>();
        HashMap<Character,Integer>Map2=new HashMap<>();
        String s1="geeks";
        String s2="kseeg";
        System.out.println(boolen(s1,s2,Map1,Map2));
    }
    public static boolean boolen(String s1,String s2,HashMap<Character,Integer>map1,HashMap<Character,Integer>map2){
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(map1.containsKey(ch)){
                int freq=map1.get(ch);
                map1.put(ch, freq+1);
            }
            else map1.put(ch,1);
        }
        for(int i=0;i<s2.length();i++){
            char ch=s2.charAt(i);
            if(map2.containsKey(ch)){
                int freq=map2.get(ch);
                map2.put(ch, freq+1);
            }
            else map2.put(ch,1);
        }
        if(map1.size()!=map2.size()) return false;
        for(char ch:map2.keySet()){
           if(!map1.containsKey(ch)) return false;
            if (!map1.get(ch).equals(map2.get(ch))) return false;
        }
        return true;
    }
}

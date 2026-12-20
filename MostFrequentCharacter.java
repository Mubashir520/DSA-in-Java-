import java.util.HashMap;
import java.util.Map;

public class MostFrequentCharacter {
    public static void main(String[] args) {
        HashMap<Character,Integer>map=new HashMap<>();
        String s="mubashirwaheed";

        System.out.println(getMaxOccuringChar(s,map));
    }
     public static  char getMaxOccuringChar(String s,HashMap<Character,Integer>map) {
        
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(map.containsKey(ch)){
            int freq=map.get(ch);
            map.put(ch, freq+1);
        }
        else map.put(ch,1);
    }
    int maxfreq=0;
    for(char ch:map.keySet()){
        int freq=map.get(ch);
        if(freq>maxfreq){
            maxfreq=freq;
        }
    }
    char ans='z';
    for(char ch:map.keySet()){
        int freq=map.get(ch);
        if(freq==maxfreq && ch<=ans){
            ans=ch;
        }
    }
     return ans;  
    }
}

import java.util.HashMap;

public class Countnumberofequalpairsinastring {
    public static void main(String[] args) {
        HashMap<Character,Integer>map=new HashMap<>();
        String s="mubashir";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                int freq=map.get(ch);
                map.put(ch, freq+1);
            }
            else{
                map.put(ch, 1);
            }
        }
        long pairs=0;
        for(char ch:map.keySet()){
            int freq=map.get(ch);
            pairs+=freq*freq;
        }
        System.out.println(pairs);
    }
}

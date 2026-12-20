import java.util.HashMap;

public class CountEvenLetter {
    public static void main(String[] args) {
        String s="abacaba";
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                int freq=map.get(ch);
                map.put(ch,freq+1);
            }
            else map.put(ch,1);
        }
        int count=0;
       for(char ch:map.keySet()){
        if(map.get(ch)%2==0){
            count++;
        }
       }
       System.out.println(count);
    }
}

import java.util.HashSet;

public class LongestSubString {
    public static void main(String[] args) {
        HashSet<Character>set=new HashSet<>();
        String s="ulangwar";
       int  j=0;
       int  i=0;
       int maxlen=0;
       while(j<s.length()){
        char ch=s.charAt(j);
        if(!set.contains(ch)){
            set.add(ch);
           
            j++;
        }
        
        else{
            int len=j-i;
            maxlen=Math.max(maxlen, len);
            while(s.charAt(i)!=s.charAt(j)){
                ch=s.charAt(i);
                set.remove(ch);
                i++;
            }
            i++;
            j++;
        }
       }
       int len=j-i;
            maxlen=Math.max(maxlen, len);
System.out.println(maxlen);
    }
}

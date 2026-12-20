import java.util.Arrays;

public class MostFreqentCharacter {
    public static void main(String[] args) {
        String s="characcccter";
        int maxcount=0;
        int count=0;
        char maxchar=s.charAt(0);
        for(int i=0;i<s.length();i++){
            count=0;
            char currentchar=s.charAt(i);
            for(int j=0;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    count++;
                    
                }
            }
            if(count>maxcount){
                maxcount=count;
                maxchar=currentchar;
            }
            else if(currentchar<maxchar){
                maxchar=currentchar;
            }
        }
        System.out.println(maxcount+" "+maxchar);
    }
}

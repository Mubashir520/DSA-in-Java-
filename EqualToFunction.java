public class EqualToFunction {
    public static void main(String[] args) {
        String s="Mubashir";
        String s1="Mubashir";
        System.out.println(equal(s,s1));
    }
    public static boolean equal(String s,String s1){
        if(s.length()!=s1.length())return false;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=s1.charAt(i)){
                return false;
            }
        }
       return true;
    }
}

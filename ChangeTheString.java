public class ChangeTheString {
    public static void main(String[] args) {
        String s="Abcd";
       System.out.println(print(s));
    }
    public static String print(String s){
        int i=0;
        if(s.charAt(i)>=97){
            return s.toLowerCase();
        }
        else return s.toUpperCase();
    }
}

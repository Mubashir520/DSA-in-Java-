public class ToggleCase {
    public static void main(String[] args) {
        StringBuilder s=new StringBuilder("geeksForgEeks");
        System.out.println(Tooglecase(s));
    }
    public static String Tooglecase(StringBuilder s){
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
       if(ch>='A'&& ch<'Z'){
        s.setCharAt(i, Character.toLowerCase(ch));
       }
       else{
        s.setCharAt(i, Character.toUpperCase(ch));
       }

        
        
    }
       return s.toString();
}
}

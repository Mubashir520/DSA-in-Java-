public class ToggleCase2 {
    public static void main(String[] args) {
        String s="geeksForgEeks";
        StringBuilder a=new StringBuilder(s);
        System.out.println(ToggleCase(a));
    }
    public static String ToggleCase(StringBuilder a){
        for(int i=0;i<a.length();i++){
            char ch=a.charAt(i);
            if(ch>='A' && ch<='Z'){
                a.setCharAt(i, Character.toLowerCase(ch));
            }
            else{
                a.setCharAt(i, Character.toUpperCase(ch));
            }
        }
        return a.toString();
    }
}

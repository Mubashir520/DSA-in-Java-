public class ConvertStringToLowerCase {
    public static void main(String[] args) {
        String s="ABCddE";
        System.out.println(lowercase(s));
    }
    public static String lowercase(String s){
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>=65) return s.toLowerCase();
        }
        return "tre";
    }
}

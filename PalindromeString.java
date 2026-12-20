public class PalindromeString {
    public static void main(String[] args) {
        String s="raceebbcar";
        int i=0;
        int j=s.length()-1;
        while(i<j){
           if(s.charAt(i)!=s.charAt(j)){
            System.out.println(false);
           } 
           i++;
           j++;
           
        }
        System.out.println("yes it is palindrome");
    }
}

public class ValidPalindrome {
    public static void main(String[] args) {
        String s="A man, a plan, a canal: Panama";
        // String x=s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        // System.out.println(s.toLowerCase().replaceAll("[^a-zA-Z0-9]", ""));
        System.out.println(boolen(s));
        // System.out.println(x);
    }
    public static boolean boolen(String s){
        String x=s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        int i=0;
        int j=x.length()-1;
        while(i<=j){
            if(x.charAt(i)!=x.charAt(j)) return false;
           else{ i++;
             j--;}
        }
        return true; 
    }
   
}



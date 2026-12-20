public class SubStringInString {
    public static void main(String[] args) {
        String s = "Mubashirwaheed";
        System.out.println(s.substring(8));//output waheed it started to print the string from index we give like we give 8 so it print the entire string after 8 also inlcluding itself
        System.out.println(s.substring(0));//mubashirwaheed
        System.out.println(s.substring(7));//rwaheed
        System.out.println(s.substring(0,8));// the 0 is begin index and 8 is end index the value that is on 0 index is inlcude but the value on index 8 is not inlcude during the output of the string so in output we got Mubashir becuase the r is at seventh index and on 8th index was w which is excluded
        System.out.println(s.substring(1,s.length()));//output ubashirwaheed
        System.out.println(s.substring(1, s.length()-1));//output ubashirwahee it prints the string from index 1 to s.length() which is 14 -1 which becomes 13 but in indexing it s.length()-1 is 13-1 is 12 
        
    }
}

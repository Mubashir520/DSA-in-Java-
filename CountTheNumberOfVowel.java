import java.util.Scanner;

public class CountTheNumberOfVowel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name :");
        String s=sc.nextLine();
        int count=0;
        int count1=0;
        for(int i=0;i<s.length();i++){
            if('a'==s.charAt(i) || 'e'==s.charAt(i) || 'i'==s.charAt(i) || 'o'==s.charAt(i) || 'u'==s.charAt(i) || 'A'==s.charAt(i)|| 'E'==s.charAt(i) ||'O'==s.charAt(i) || 'I'==s.charAt(i)|| 'U'==s.charAt(i)){
                count++;
            }
            
            else{
                count1++;
            }
        }
        System.out.println(s.length());
        System.out.println("Vowels in a given string"+count);
        System.out.println("Cansonet in a string is "+count1);
    }
}

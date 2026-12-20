import java.util.Scanner;

public class FunctionsOfString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="Mubashir";
        System.out.println(s.charAt(7));//it print the value of specific index like if we have a string like Mubashir it's indexing is start from 0->M 1->u 2->b 3->a 4->s 5->h 6->i 7->r so when we write s.charat(5) the value at index 5 will be print 
        System.out.println(s.length());//it prints the size of the varibale in which we are storing our string here we are stroing mubashir as a string in our variable name s so the length will be 8 
    }
}

import java.util.Scanner;

public class FirstLecture {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name :");
        String s = sc.nextLine();
        System.out.println(s);
        System.out.println("Enter about yourself :");
        String x=sc.next();//it will only print behind the space like if the user enter the string like this "He is a student of 6th semester" it will print only He becuase after He space comes and it will not print the other string 
        //but in nextLine it print all the string that is entered by the user
        System.out.println(x);
        

    }
}

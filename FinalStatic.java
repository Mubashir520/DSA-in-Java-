import java.util.Scanner;
class cricketteam{
    // final String country="Pakistan";// final ki value change nahi hoti aur declared hony waly objects ka lia same rhti hai 
    static String country="India";
    int runs;
    int jerseyno;
    String name;
    double avg;
    cricketteam(){

    }

}
public class FinalStatic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        cricketteam c2=new cricketteam();
        cricketteam c1=new cricketteam();
       
        c2.country="newzeland";
         c1.country="pakistan";
        System.out.println(c1.country);
        System.out.println(c2.country);
    }
}

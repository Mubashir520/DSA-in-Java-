import java.util.Scanner;

class Student {
    String name;
    private int rollno;
    String fatherName;

    void setter(Scanner sc) {
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        
    }
   
}

public class GetterSetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();
        s.setter(sc);
        s.getdetails(sc);
    }
}



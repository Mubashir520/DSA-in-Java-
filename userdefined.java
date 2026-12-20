import java.util.Scanner;

 public class userdefined {
    static class Student {
       String name;
       int rollno;
       double cgpa;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // Scanner sc1=new Scanner;)
       Student s =new Student();
       System.out.println("enter your details: ");
        s.name="mubashir";
       
        s.rollno=sc.nextInt();
        s.cgpa=sc.nextInt();
         Student s2 =new Student();
        s2.name="moneeb";
    System.out.println("enter your roll no "+s2.name);
        s2.rollno=sc.nextInt();
        s2.cgpa=3.43;
        Student s3=new Student();
        s3.name="ali raza";
        s3.rollno=537;
        s3.cgpa=2.4;
        System.out.println(s.name+" "+s.rollno+" "+s.cgpa);
        System.out.println(s2.name+" "+s2.rollno+" "+s2.cgpa);
        System.out.println(s3.name+" "+s3.rollno+" "+s3.cgpa);
        s3.cgpa=3.6;
        System.out.println(s3.name+" "+s3.rollno+" "+s3.cgpa);
    }
}



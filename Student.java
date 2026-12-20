import java.util.Scanner;

public static class Student {
   String name;
   int rollno;
   String Father_name;
   int age;
   double cgpa;
    void show(){
        System.out.println(name+" "+rollno+" "+Father_name+" "+age+" "+cgpa);
    }
}
// public static void change(car c1){
// c1.name="kia sonet";
// }
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
   Student s=new Student();
   Student s1=new Student();
   s.name="Mubashir waheed";
   s.Father_name="Abdul waheed";
   s.age=23;
   s.rollno=520;
   s.cgpa=3.43;
   s.show();
   s1.show();

}


import java.util.Scanner;

static class Student{
String name;
String father_name;
int rollno;
int age;
}
public static void print(Student x){
    System.out.println(x.name+" "+x.father_name+" "+x.rollno+" "+x.age );

}
public static void change(Student x){
    x.name="muzammal jutt";//here the value is changed for name of s1

}
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    Student s=new Student();
    s.name="mubashir";
    s.father_name="Abdul waheed";
    s.age=23;
    s.rollno=520;
    Student s1=new Student();
    s1.name="mubashir";
    s1.father_name="Abdul waheed";
    s1.age=23;
    s1.rollno=520;
    print(s);
    print(s1);//pass by reference
    change(s1);// we can change the stored data by using methods (by passing values)
    print(s1);

}
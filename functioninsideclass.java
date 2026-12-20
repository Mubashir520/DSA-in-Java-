import java.util.Scanner;


    public static class Student{
        String name;
        int rollno;
        String Father_name;
        double cgpa;
        void show(){
            System.out.println(name+" "+rollno+" "+Father_name+" "+cgpa);
        }
        void change(Student x){
           
            x.name="muzammal";// stored value is changed by passing value
           
        }
    }

public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    Student s=new Student();
    s.name="mubashir";
    s.Father_name="abdul waheed";
    s.rollno=520;
    s.cgpa=3.43;
    Student s1=new Student();
    s1.name="mubashir";
    s1.Father_name="abdul waheed";
    s1.rollno=520;
    s1.cgpa=3.43;
    s.show();
    s.change( s);// pass by reference
    s.show();
    s1.show();
    s1.change(s1);
    s1.show();
}

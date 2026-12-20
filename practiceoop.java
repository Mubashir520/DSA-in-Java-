import java.util.Scanner;
 class student{
    String name;
    String Father_name;
    private int rollno;
    int age;
    double cgpa;
    int array[];
    student(String name,String Father_name,int rollno,int age,double cgpa,int s){
       this.name=name;
       this.Father_name=Father_name;
       this.rollno=rollno;
       this.age=age;
       this.cgpa=cgpa;
       this.array[s]=array[s];
       
    }
    student(String name, String Father_name){
        this.name=name;
        this.Father_name=Father_name;

    }
   void print(){
        System.out.println(name+" "+Father_name+" "+rollno+" "+age+" "+cgpa+" "+array[0]);
    }
    
}

public class practiceoop{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        student s=new student("mubashir","abdul waheed",520,23,3.43,4);
        student s1=new student("mudasser","abdul waheed",521,24,3.54,4);
        student s2=new student("muzammal","abdul waheed");
        s.print();
        s1.print();
        s.array[0]=43;
        s.print();
        s1.array[0]=34;
        s1.print();
        // s2.print1();
        // s.Father_name="murtaza";
        // s.print();

    }
}


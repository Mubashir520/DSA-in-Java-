 import java.util.Scanner;
 class Student{
    String name;
    private int rollno;
    String father_name;
    void print(){
        System.out.println(name+" "+rollno+" "+father_name);
    }
    // int getrollno(){
    //     return rollno;
    // }
    void setrollno(int x){
        rollno=x;
    }

}
public class encapsulation{
public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
    Student s=new Student();
    s.name="mubashir";
    s.father_name="Abdul waheed";
    s.setrollno(45);// set ko ham iss lia use kiya hai kiu ka roll no private tha ham directly uss ko vlaue nahi dy skty thy jasy ham na name aur father_name ko di to uss ko access krny ka lia mtlb rollno ki value set krny ka lia ham ny aik function bana setter ka nam sy jo user sy value as a paramter ly gy aur rollno ma set kr dy ga iss traha ham private declare variable ma apni value ko set kr skty hai yaa initilize kr skty hai 
    
    s.print();

}
}
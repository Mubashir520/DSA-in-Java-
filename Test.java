   class Student{
    String name;
    private int rollno;
    String father_name;
   private void print(){
       
        System.out.println(name+" "+father_name+" "+rollno);
    }
void show(Student s){
    s.rollno=520;
    print();
}
}
public class Test {
    public static void main(String[] args) {
       Student s=new Student();
       Student s1=new Student();
       s.name="mubashir";
  s.show(s);
    }
}


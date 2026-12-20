import java.util.Scanner;
class mubashir{
  private  String name;
   private int rollno;
   private String Father_name;
   mubashir(String name, int rollno, String Father_name){
    this.name=name;
    this.Father_name=Father_name;
    this.rollno=rollno;

  }
  void print(){
    System.out.println(name+" "+Father_name+" "+rollno);
  }

}
public class constructors {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        mubashir m=new mubashir("mubashir",520,"Abdul waheed");
        m.print();
        

    }
}

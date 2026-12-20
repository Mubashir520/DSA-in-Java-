import java.util.Scanner;
public static class dog{
    void speak(){
        System.out.println("bahu bahu");
        System.out.println("dog");
    }
}
public static class cat{
    void speak(){
        System.out.println("meow meow");
    }
}
public static class pikachu{
    void speak(){
        System.out.println("pika pika");
    }
}
public static class human{
    String name;
    int rollno;
    String father_name;

    void speak(human x){
        x.name="mudasser jutt";
        System.out.println("hello world!");
        System.out.println(name+" "+father_name+" "+rollno);
    }
}
public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
    dog d=new dog();
    cat c=new cat();
    pikachu p=new pikachu();
    human h=new human();
    h.name="mubashir waheed";
    h.father_name="Abdul waheed";
    h.rollno=520;
    h.speak(h);
    d.speak();
    c.speak();
    p.speak();
    // h.speak();
}
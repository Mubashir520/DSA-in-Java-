import java.util.Scanner;
public class revisionoops {
    private static class pikachu{
        int power;
        String type;
        String name;
        pikachu(int power,String type,String name){
            this.name=name;
            this.type=type;
            this.power=power;
        }
        void print(){
            System.out.println(power+" "+type+" "+name);
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        pikachu pikachu=new pikachu(70, "Electric","Pikachu");
        pikachu.print();
    }
}

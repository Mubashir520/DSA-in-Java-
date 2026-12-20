import java.util.*;
class complexnumber1{
int x;
int y;
complexnumber1(int x,int y){
    this.x=x;
    this.y=y;
}
void print(){
    System.out.println(x+"+"+y+"i");
}
void add(int x,int y){
    x=x+x;
    y=y+y;
    System.out.println(x+"+"+y+"i");
}
void multiply(int x,int y){
    x=x*x;
    System.out.println(x+"+"+y+"i");

}
}
public class complexnumber {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
    complexnumber1 c=new complexnumber1(4, 4);
    c.print();
      c.add(4,5);  
    c.multiply(2,5);
    } 
}

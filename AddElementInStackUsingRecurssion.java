import java.util.Stack;

public class AddElementInStackUsingRecurssion {
    public static void main(String[] args) {
        Stack<Integer>st1=new Stack<>();
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);
        st1.push(50);
        int value=60;
         PushAtBottam(st1,value);
         System.out.println(st1);
    }
   public static void PushAtBottam(Stack<Integer> st1,int value){
    if(st1.size()==0){
        st1.push(value);
        return;
    }
    int top=st1.pop();
    PushAtBottam(st1, value);
    st1.push(top);
   }
}

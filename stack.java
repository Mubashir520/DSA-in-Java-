
import java.util.*;
public class stack {
    public static void main(String[] args) {
        Stack<String> st=new Stack<>();
        System.out.println(st.pop());// stack underflow because no element in the stack 
        System.out.println(st.peek());// system will throw an exception of empty stack
        st.push("Mubashir waheed");
        st.push("Abdul waheed");
        st.push("mudasser");
        st.push("muzammal");
        st.push("saqlain asgher");
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println("the size of stack is "+st.size());
        st.pop();
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println("the size of stack is "+st.size());
        System.out.println(st.pop());
        String st1=st.pop();
        System.out.println(st1);
    }
}

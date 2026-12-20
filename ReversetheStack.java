import java.util.Stack;

public class ReversetheStack {
    public static void main(String[] args) {
        //here we will use three stacks 
        Stack<Integer>st1=new Stack<>();//stack 1 
        Stack<Integer>st2=new Stack<>();//stack 2
        Stack<Integer>st3=new Stack<>();//stack 3
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);
        st1.push(50);
        // stack 1 is 10 20 30 40 50 here peek element is 50 and bottom is 10 because it comes first first in last out 
       System.out.println(st1);
       while(st1.size()>0){
        st2.push(st1.pop());// this line will first pop element from stack 1 and will push it into stack 2 like this 50 40 30 20 10
       }
       System.out.println(st2);
       while(st2.size()>0){
        st3.push(st2.pop());// this line will first pop the stack 2 and will push it to stack 3 like this 10 20 30 40 50 
       }
       System.out.println(st3);
       while(st3.size()>0){
        st1.push(st3.pop());// this line will pop first element from the stack3 and will push it to stack 1 like this 50 40 30 20 10 
       }
       System.out.println(st1);

    }
}

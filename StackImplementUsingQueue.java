//pop efficient approach

import java.util.Stack;

class MyQueue{
    Stack<Integer>st=new Stack<>();
     Stack<Integer>st1=new Stack<>();
     void add(int val){
      while(st.size()>0){
        st1.push(st.pop());
      }
      st.push(val);
      while(st1.size()>0){
        st.push(st1.pop());
      }
     }
     int peek(){
       
        while(st1.size()>0){
            st.push(st1.pop());
        }
        int x=st.peek();
        return x;
     }
     int remove(){
        
        while(st1.size()>0){
            st.push(st1.pop());
        }
        int x=st.pop();
        return x;
     }
     void display(){
      while(st.size()>0){
        st1.push(st.pop());
      }
      while(st1.size()>0){
        System.out.print(st.push(st1.pop())+" ");
      }
       
     }

}
public class StackImplementUsingQueue {
    public static void main(String[] args) {
        MyQueue q=new MyQueue();
        q.add(10);
        q.add(20);
       System.out.println(q.peek());
       q.add(30);
       q.add(40);
       System.out.println(q.remove());
       System.out.println(q.peek());
        q.display();
       
    }
}

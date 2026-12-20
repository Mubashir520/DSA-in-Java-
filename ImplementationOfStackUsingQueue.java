import java.util.Stack;
//add efficient approach
class MyQueue{
    int size=0;
    Stack<Integer>st=new Stack<>();
    Stack<Integer>st1=new Stack<>();
    void add(int val){
        st.push(val);
    }
    int peek(){
       if(st.size()==0){
        return -1;
       }
        while(st.size()>1){
            st1.push(st.pop());
        }
        int x=st.peek();
        while(st1.size()>0){
            st.push(st1.pop());
        }
        return x;
    }
    int remove(){
        // if(st.empty() || st1.empty()){
        //     // System.out.println("stack is empty");
        // }
        if(st.size()==0){
            return -1;
        }
        while(st.size()>1){
            st1.push(st.pop());
        }
        int x=st.pop();
        while(st1.size()>0){
            st.push(st1.pop());
        }
        return x;
    }
    void display(){
        // if(st.empty() || st1.empty()){
        //     System.out.println("stack is empty");
        // }
        while(st.size()>0){
            st1.push(st.pop());
        }
        while(st1.size()>0){
            System.out.print(st.push(st1.pop())+" ");
        }
    }
}
public class ImplementationOfStackUsingQueue {
    public static void main(String[] args) {
        MyQueue q=new MyQueue();
        q.display();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.peek());
        System.out.println();
        q.display();
    }
}

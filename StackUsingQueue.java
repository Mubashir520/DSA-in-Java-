import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Myqueue{
    Queue<Integer> q = new LinkedList<>();
    void add(int val){
       q.add(val);
       int n=q.size();
       for(int i=1;i<n;i++){
        q.add(q.remove());
       }
    }
   

    int peek(){
       return q.peek();
    }
    int pop(){
        return q.remove();
    }
    // void display(){
    //     for(int i=1;i<q.size();i++){
    //         System.out.print(q.add(q.remove())+" ");
    //     }
    // }
}
public class StackUsingQueue {
    public static void main(String[] args) {
        Myqueue q=new Myqueue();
        q.add(10);
        q.add(20);
        q.add(30);
        System.out.println(q.peek());
        System.out.println(q.pop());
       

    }
}

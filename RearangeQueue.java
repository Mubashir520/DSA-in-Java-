import java.util.LinkedList;
import java.util.Queue;

class RearangeQueue1{
    Queue<Integer>q=new LinkedList<>();
     Queue<Integer>q1=new LinkedList<>();
   int n;
    void add(int val){
        q.add(val);
   n=q.size();
    }
    void SeconQueue(){
        for(int i=0;i<n/2;i++){
            q1.add(q.remove());
        }
        
    }
   


   
    
}
public class RearangeQueue {
    public static void main(String[] args) {
        RearangeQueue1 r=new RearangeQueue1();
        r.add(1);
        r.add(2);
        r.add(3);
        r.add(4);
        r.add(5);
        r.add(6);
        r.add(7);
        r.add(8);
        System.out.println(r.size());
    }
}

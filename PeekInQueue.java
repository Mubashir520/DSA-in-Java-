import java.util.LinkedList;
import java.util.Queue;

public class PeekInQueue {
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(10);//index 0
        q.add(20);//index 1
        q.add(30);//index 2
        q.add(40);//index 3
        q.add(50);//index 4
        q.add(60);//index 5
        int n=q.size();
        //mujy 4th index par pri value ko peek krna hai
        for(int i=0;i<4;i++){
            q.add(q.remove());
        }
        //after this loop
        //-----------------
        //50 60 10 20 30 40
        //here the peek in the queue is now 50 
        //-----------------
        System.out.println("the peek element in the queue is "+q.peek());
        //now again 
        for(int i=1;i<=n-4;i++){
            q.add(q.remove());
        }
        System.out.println(q);
       
        
    }
}

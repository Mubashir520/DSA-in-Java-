import java.util.LinkedList;
import java.util.Queue;

public class PracticeQueue {
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(10);//index 0
        q.add(20);//index 1
        q.add(30);//index 2
        q.add(40);//index 3
        q.add(50);//index 4
        q.add(60);//index 5
        //---------------------------
        //front-> 10 20 30 40 50 60<-Rear 
        //--------------------------
        //In queue the value is peaked and remove from front and the value is add from rear
        //if i write q.add(70) it's means the value is adding from rear
        System.out.println(q);
        //Traversing in queue
        int n=q.size();//it will hold the size of the queue
        for(int i=1;i<=n;i++){
            System.out.print(q.peek()+" ");
            q.add(q.remove());
        }
        System.out.println();
        //add a value at index 3
        // here in this code 0 base indexing
       for(int i=0;i<3;i++){
        q.add(q.remove());
       }
       
       //after this loop queue will after 3 iteration
       //-----------------
       //40 50 10 20 30 so when i try to add value the value will be add from rear
       //-----------------y
       q.add(70);
       for(int i=1;i<=n-3;i++){
        q.add(q.remove());
       }
       System.out.println(q);
       //r
    }
}

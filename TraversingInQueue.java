import java.util.LinkedList;
import java.util.Queue;

public class TraversingInQueue {
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        q.add(70);
        System.out.println("the size of the queue is "+q.size());
      int n=q.size();
      for(int i=1;i<=n;i++){
        q.add(q.remove());
      }
      System.out.println(q);
    }
}

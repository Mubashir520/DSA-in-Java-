import java.util.*;
import java.util.LinkedList;
public class QueuesUsingStacks {
    public static void main(String[] args) {
      Queue<Integer>q=new LinkedList<>();
      q.add(1);
      q.add(2);
      q.add(3);
      System.out.println(q.remove());
      System.out.println(q.peek());
      System.out.println(q.size());
      System.out.println();
      System.out.println(q.contains(3));
    


    }
}

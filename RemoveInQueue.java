import java.util.LinkedList;
import java.util.Queue;

public class RemoveInQueue {
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(10);//index 0
        q.add(20);//index 1
        q.add(30);//index 2
        q.add(40);//index 3
        q.add(50);//index 4
        q.add(60);//index 5
        int n=q.size();
       
        //remove value at index 3
        for(int i=0;i<3;i++){
            q.add(q.remove());
          
        }
        
        //after this loop queue become
        //------------------
        //front->40 50 60 10 20 30<-Rear
        //------------------
        //remove and deletion can be done only on front
        System.out.println(q.remove());
        for(int i=1;i<=q.size()-3;i++){
            q.add(q.remove());
        }
        System.out.println(q);


    }
}

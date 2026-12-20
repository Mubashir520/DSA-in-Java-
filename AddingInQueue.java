import java.util.LinkedList;
import java.util.Queue;

public class AddingInQueue {
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(10);//index 0
        q.add(20);//index 1
        q.add(30);//index 2
        q.add(40);//index 3
        q.add(50);//index 4
        int n=q.size();
        //add at index 4
        for(int i=0;i<4;i++){
            q.add(q.remove());
        }
        q.add(60);
        //after loop
        //--------------------
        //50 10 20 30 40 60  queue's values
        // 5   0 1   2  3  4 index 
        //--------------------
        for(int i=1;i<=n-4;i++){
            q.add(q.remove());
        }
        System.out.println(q);
        // int size=0;
        // for(int i=0;i<3;i++){
            
        //     q.add(q.remove());
        //     size++;
        // }
        // q.add(60);
        // System.out.println(size);
        // for(int i=1;i<=n-size;i++){
        //     q.add(q.remove());
        // }
        // System.out.println(q);
        

    }
}


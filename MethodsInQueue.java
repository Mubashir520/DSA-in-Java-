import java.util.LinkedList;
import java.util.Queue;

public class MethodsInQueue {
    private static void display(Queue<Integer>q){
        int n=q.size();
        for(int i=1;i<=n;i++){
            System.out.print(q.peek()+" ");
            q.add(q.remove());
        }
        System.out.println();
    }
    // private static void AddAtIndex(Queue<Integer>q,int index,int val){
    //     int n=q.size();
    //     for(int i=0;i<index;i++){
    //         q.add(q.remove());
    //     }
    //     q.add(val);
    //     for(int i=1;i<=n-index;i++){
    //         q.add(q.remove());
    //     }
    //     System.out.println(q);

    // }
    // private static int peek(Queue<Integer>q,int index){
    //     for(int i=0;i<index;i++){
    //         q.add(q.remove());
    //     }
    //     return q.peek();
    //     //------------------
    //     //10 20 30 40 50 60 
    //     //0   1  2  3  4  5 
    //     //-----------------
    // }
    private static int Remove( Queue<Integer>q,int index){
        int n=q.size();
        for(int i=0;i<index;i++){
            q.add(q.remove());
        }
        return q.remove();
        

    }

    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        q.add(10);//index 0
        q.add(20);//index 1
        q.add(30);//index 2
        q.add(40);//index 3
        q.add(50);//index 4
        q.add(60);//index 5
        display(q);
        // AddAtIndex(q,3,70);
        // System.out.println(peek(q,4));
        System.out.println(Remove(q,4));
    }
}

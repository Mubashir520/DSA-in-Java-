import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseKthElementInQueue {
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();
        Stack<Integer>st=new Stack<>();
        int k=3;
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        int n=q.size();
        for(int i=1;i<=3;i++){
            st.push(q.remove());
        }
        while(st.size()!=0){
            q.add(st.pop());
        }
        for(int i=1;i<=n-k;i++){
            q.add(q.remove());
        }
        System.out.println(q);
    }
}

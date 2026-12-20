import java.util.Stack;

public class IndexingInStack {
    public static void main(String[] args) {
        Stack<Integer>st1=new Stack<>();
        Stack<Integer>st2=new Stack<>();
        st1.push(10);//index 1
        st1.push(20);//index 2
        st1.push(30);//index 3
        st1.push(40);//index 4
        st1.push(50);//index 5
        st1.push(60);//index 6
        st1.push(70);//index 7
        st1.push(80);//index 8
        st1.push(90);//index 9
        st1.push(100);//index 10
        while(st1.size()>3){
            st2.push(st1.pop());
        }
        st1.push(10000);
        while(st2.size()>0){
            st1.push(st2.pop());
        }
        System.out.println(st1);
        System.out.println(st1.size());
    }
}

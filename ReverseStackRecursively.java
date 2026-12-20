import java.util.Stack;

public class ReverseStackRecursively {
    public static void main(String[] args) {
       Stack<Integer>st=new Stack<>();
       st.push(10);
       st.push(20);
       st.push(30);
       st.push(40);
       st.push(50);
       Reverse(st);
       System.out.println(st);
    }
    public static void Reverse(Stack<Integer>st){
        if(st.size()<=1) return;
        int top=st.pop();
        Reverse(st);
        PushElementatBottom(st,top);
    }
    public static void PushElementatBottom(Stack<Integer>st,int ele){
        if(st.size()==0){
            st.push(ele);
            return;
        }
        int top=st.pop();
        PushElementatBottom(st,ele);
        st.push(top);
    }
}

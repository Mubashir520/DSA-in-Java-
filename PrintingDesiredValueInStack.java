import java.util.Stack;

public class PrintingDesiredValueInStack {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        Stack<Integer>st1=new Stack<>();
        st.push(10);//0 index
        st.push(20);//1 index
        st.push(30);//2 index
        st.push(40);//3 index
        st.push(50);//4 index
        st.push(60);//5 index
        st.push(70);//6 index
        System.out.println(st.size());
        while(st.size()>4){
            st1.push(st.pop());
        }
      System.out.println(st1.peek());
    }
}

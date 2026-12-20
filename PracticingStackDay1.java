import java.util.Stack;

public class PracticingStackDay1 {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        Stack<Integer>st1=new Stack<>();
        st.push(10);//0 index
        st.push(20);// 1 index
        st.push(30);//2 index
        st.push(40);//3 index
        st.push(50);//4 index
        st.push(60);//5 index
        st.push(70);//6 index
        st.push(80);//7 index
        st.push(90);//8 index
        st.push(100);//9 index
        int index=2;
       while(st.size()>index+1){
      st1.push(st.pop());
       }
       System.out.println(st.peek());
       st.push(10000);
       System.out.println(st);
       System.out.println(st1);
    }
}

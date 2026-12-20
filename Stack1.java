import java.util.ArrayList;
import java.util.Stack;
public class Stack1 {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        ArrayList<Integer>a=new ArrayList<>();
    //    Stack<Integer>st1=new Stack<>();
       st.push(5);
       st.push(1);
       st.push(3);
       st.push(2);
       st.push(6);
       while(st.size()>0){
        a.add(st.pop());
       }
       int n=a.size();
       for(int i=0;i<n-1;i++){
       for(int j=i+1;j<n;j++){
       if (a.get(i) < a.get(j)) {
                    int temp = a.get(i);
                    a.set(i, a.get(j));
                    a.set(j, temp);
                }
       }
       }
      System.out.println(a);
      for(int ele:a){
        st.push(ele);
      }
      System.out.println(st);
        
}
}

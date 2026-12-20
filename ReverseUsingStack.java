import java.util.*;
public class ReverseUsingStack {
    public static void main(String[] args) {
        String s="GeeksforGeeks";
        Stack<Character>st=new Stack<>();
        Stack<Character>st1=new Stack<>();
        Stack<Character>st2=new Stack<>();
        for(int i=0;i<s.length();i++){
            st.push(s.charAt(i));
        }
        while(st.size()>0){
            st1.push(st.pop());
        }
        while(st1.size()>0){
            st2.push(st1.pop());
        }
        while(st2.size()>0){
            st.push(st2.pop());
        }
        System.out.println(st);

    }
}

import java.util.Stack;

public class RemoveConsectiveChacacter {
  public static void main(String[] args) {
    String s="aaaaabbbbbcccdde";
    Stack<Character>st=new Stack<>();
    int n=s.length();
    for(int i=0;i<n;i++){
        char ch=s.charAt(i);
        if(st.isEmpty()|| st.peek()!=ch){
            st.push(ch);
        }
    }
    System.out.println(st);
}
}

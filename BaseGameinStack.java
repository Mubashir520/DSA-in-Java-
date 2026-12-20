import java.util.Stack;

public class BaseGameinStack {
    public static void main(String[] args) {
        String s="5-24CD9++";
        Stack<Integer>st=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='C'){
                st.pop();
            }
            else if(ch=='D') st.push(2*st.peek());
            else if(ch=='+'){
                int top=st.pop();
                int top2=st.peek();
                int sum=top+top2;
                st.push(top);
                st.push(sum);
            }
            else{
                if(Character.isDigit(ch)){
                      int num = ch - '0';
        st.push(num);
                }
            }
        }
        int sum=0;
        while(st.size()!=0){
            sum=sum+st.pop();
        }
        System.out.println("the sum of the stake is"+sum);
    }
//     String s = "5-24CD9++";
// Stack<Integer> st = new Stack<>();

// int n = s.length();

// for(int i = 0; i < n; i++){
//     char ch = s.charAt(i);
    
//     if(Character.isDigit(ch)){
//         int num = ch - '0';   // convert char to int
//         st.push(num);
//         System.out.println(num);
//     }
// }
}

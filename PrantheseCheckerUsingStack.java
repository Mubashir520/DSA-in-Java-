import java.util.Stack;

public class PrantheseCheckerUsingStack {
    public static void main(String[] args) throws Exception {
        String s="({[({[([])]})]})";
       Stack<Character>st=new Stack<>();
       int n=s.length();//6
       // in this n the value of length will be stored n->6
       if(n%2!=0){//yaha ham check kry ga kiya given string odd hai ky even agr to even theek hai aur agr odd hui to aik braces miss hai 
      System.out.println("given string is odd");
       }
       for(int i=0;i<n;i++){
        char ch=s.charAt(i);
        if(ch=='('||ch=='['||ch=='{') st.push(ch);
        else{
            if(st.isEmpty()){
                System.out.println("the stack is empty because no one element is matched");
            }
            char top=st.peek();
            if(samestyle(top,ch)) st.pop();
        
        else
            System.out.println("nothing is in stack");
        }
       }
if(st.isEmpty()){
System.out.println("code is running successfully");
}
    }
    public static boolean samestyle(char t,char c){
        if(t=='('&& c==')') return true;
         if(t=='['&& c==']') return true;
          if(t=='{'&& c=='}') return true;
          return false;
    }
}

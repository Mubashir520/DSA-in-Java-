import java.util.Stack;
import java.util.stream.Gatherer.Integrator;

public class Day2PracticeInStack {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        st.push(10);//0 index
        st.push(20);//1 index
        st.push(30);//2 index
        st.push(40);//3 index
        st.push(50);//4 index
        st.push(60);//5 index
        st.push(70);//6 index
        st.push(80);//7 index
        st.push(90);//8 index
        st.push(100);//9 index
         Stack<Integer>st1=new Stack<>();
         Stack<Integer>st2=new Stack<>();
         System.out.println(st);
         //reversing the stack using recursion
         reverse(st);
         System.out.println(st);
    }
    public static void reverse(Stack<Integer>st){
        if(st.size()==1)
            return;
        int top=st.pop();
        reverse(st);
        st.push(top);
    }
}
//  //Reverse the stack element 
        //  System.out.println("before reversing ");
        //  System.out.println(st);
        // while(st.size()!=0){
        //     st1.push(st.pop());
        // }
        // while(st1.size()!=0){
        //     st2.push(st1.pop());
        // }
        // while(st2.size()!=0){
        //     st.push(st2.pop());
        // }
        // System.out.println("After reversing");
        // System.out.println(st);
    //     int index =2;
    //     while(st.size()>index+1){
    //        int top=st.pop();
    //        st1.push(top);
    //     }
    //     System.out.println("The value at index 2 is "+st.peek());
    //     st.push(550);

    //     System.out.println("the elements in stack 1 is "+st);
    //     System.out.println(st.peek());
    //     System.out.println("the element in stack 2 is "+st1);
    //     st1.push(542);
    //     st1.push(511);
    //     System.out.println(st1);
    //     System.out.println(st1.peek());
    //     while(st1.size()!=0){
    //         st.push(st1.pop());
    //     }
    //     System.out.println(st);
    //     System.out.println("Now the peek element in st is "+st.peek());
    //     while(st.size()>6){
    //         st1.push(st.pop());
    //     }
    //    System.out.println("the size of the stack 1 is "+st.size());
    //    while(st.size()!=3){
    //     st.pop();
    //    }
    //    System.out.println(st);
    //    while(st1.size()!=0){
    //     st.push(st1.pop());
    //    }
    //    System.out.println(st);
    //     System.out.println("the peek element in st is "+st.peek());
    //     System.out.println("the elements in stack 1 "+st);
    //     System.out.println("the size of the stack is "+st.size());
    //    Stack<Integer>st1=new Stack<>();
    //    while(st.size()!=0){
    //     int top=st.pop();
    //     st1.push(top);
    //    }
    //    System.out.println("The elements of stack 2 after traversing in stack 1 "+st1);
    //    System.out.println("the size of the stack 2 is "+st1.size());
    //    System.out.println("the peak element is st2 "+st1.peek());

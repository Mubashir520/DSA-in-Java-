class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class myStack{
    node head;
    int len;
    int peek() throws Exception{
        if(head==null){
          throw new Exception("stack overflow error");
        }
        return head.val;
    }
    void push(int val){
        node temp=new node(val);
        if(len==0){
            head=temp;
        }
        else{
            temp.next=head;
            head=temp;
        }
        len++;
    }
    int pop() throws Exception{
        if(head==null){
          throw new Exception("Stack underflow error");
        }
       int x=head.val;
       head=head.next;
       len--;
       return x;
    }
    int size(){
        return len;
    }
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
}
public class Day2InStackUsingLinkedList {
    public static void main(String[] args)throws Exception {
      myStack st=new myStack();
      st.peek();
      st.pop();
     st.peek();
//     st.push(10);
//     st.push(20);
//     st.push(30);
//     st.push(40);
//     st.push(50);
//     System.out.println("The peek element is "+st.peek());
//     st.display();
//     System.out.println("The size of the stack is "+st.size());
//    System.out.println("The pop element is "+st.pop());
   
//     st.display();
//     System.out.println(st.size());
    }
}

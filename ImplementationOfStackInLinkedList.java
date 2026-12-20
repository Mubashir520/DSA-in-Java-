import java.io.EOFException;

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
            throw new EOFException("stack is empty");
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
            throw new Exception("stack is underflow");
        }
        int x=head.val;
        head=head.next;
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
public class ImplementationOfStackInLinkedList {
    public static void main(String[] args)throws Exception {
        myStack st=new myStack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.display();
        System.out.println("the peek element in the stack is "+st.peek());
        System.out.println("the size of the stack is "+st.size());

    }
}

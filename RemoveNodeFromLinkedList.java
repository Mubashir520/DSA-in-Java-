import java.util.Stack;

class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class newLinkedList{

    node head;
    node tail;
    void AddAtHead(int val){
        node temp=new node(val);
        if(head==null){
            head=temp;
        }
        else{
            temp.next=head;
            head=temp;
        }

    }
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
    Stack<Integer>st=new Stack<>();
    node temp=head;
    while(temp!=null){
        if(temp.val>temp.next.val){
            st.push(temp.val);
        }
        while(st.peek()<temp.val){
            st.pop();
        }
        st.push(temp.val);
    }
    
    
}
public class RemoveNodeFromLinkedList {
    public static void main(String[] args) {
        newLinkedList ll=new newLinkedList();
        ll.AddAtHead(8);
        ll.AddAtHead(3);
        ll.AddAtHead(13);
        ll.AddAtHead(2);
        ll.AddAtHead(5);
        ll.display();
    }
}

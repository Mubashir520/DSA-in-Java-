class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class newlinkedList{
    node head;
    node tail;
    void AddAtHead(int val){
        node temp=new node(val);
        
        if(head==null){
            head=tail=temp;

        }
        else{
            temp.next=head;
            head=temp;
        }
    }
    void display(){
        if(head==null){
        return;
        }
        node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
}
public class AddElementToHeadOfLinkedList {
    public static void main(String[] args) {
        newlinkedList ll=new newlinkedList();
        ll.AddAtHead(20);
         ll.AddAtHead(20);
          ll.AddAtHead(20);
           ll.AddAtHead(50);
        ll.display();
    }
}

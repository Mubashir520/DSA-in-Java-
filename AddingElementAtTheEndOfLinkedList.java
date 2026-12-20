class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
   

}

class linkedlist{
    node head;
    node tail;
    void AddAtHead(int val){
        node temp=new node(val);
        if(head==null){
            temp=head=tail;
        }
        else{
            temp.next=head;
            head=temp;
        }

    }
  void  AddAtTail(int val){
        node temp=new node(val);
        if(head==null) head=tail=temp;
        else{
        tail.next=temp;
        tail=temp;
        }
        
    }
    void DeleteAtHead(){
        if(head==null){
            System.out.println("List is empty");
        }
        head=head.next;
    }
    
    void display(){
        if(head==null)
            return;
        node temp=head;
        while(temp!=null){
        System.out.println(temp.val);
        temp=temp.next;
        }
    }
}

public class AddingElementAtTheEndOfLinkedList {
    // public static void print(node head){
    //     node temp=head;
    //     if(head==null) return;
    //     while(temp!=null){
    //         System.out.println(temp.val);
    //         temp=temp.next;
    //     }

    
    public static void main(String[] args) {
        // node a=new node(10);
        // node b=new node(20);
        // a.next=b;
       
        linkedlist ll=new linkedlist();
        ll.AddAtTail(50);
        ll.AddAtTail(20);
        
        ll.AddAtHead(40);
        ll.AddAtHead(50);
        ll.DeleteAtHead();
        //   ll.AddAtHead(40);
        //     ll.AddAtHead(40);
        //       ll.AddAtHead(40);
        ll.display();

    }
}

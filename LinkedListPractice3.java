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
    int size;
    void AddAtHead(int value){
        node temp=new node(value);
        if(head==null){
            head=tail=temp;
        }
        else{
            temp.next=head;
            head=temp;
        }
        size++;
    }
    void AddAtTail(int value){
        node temp=new node(value);
        if(tail==null){
            tail=head=temp;
        }
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void DeleteAtHead(int value){
        node temp=head;
        if(temp==null){
            System.out.print("List is empty");
            return;
        }
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
    }
    void insert(int value,int index){
       if(index<0 || index>size){
        System.out.print("Invalid index");
       }
       else if(index==0) AddAtHead(value);
       else if(index==size) AddAtTail(value);
       else{
        node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        node newnode=new node(value);
        newnode.next=temp.next;
        temp.next=newnode;
       }
       size++;
    }
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
}
public class LinkedListPractice3 {
    public static void main(String[] args) {
        newLinkedList ll=new newLinkedList();
         ll.AddAtHead(50);
          ll.AddAtHead(40);
           ll.AddAtHead(30);
            ll.AddAtHead(20);
        ll.AddAtHead(10);
        ll.display();
        System.out.println();
        System.out.println("The size of list is "+ll.size);
        ll.AddAtTail(60);
        ll.AddAtTail(70);
        ll.AddAtTail(80);
        ll.AddAtTail(90);
        ll.AddAtTail(100);
        ll.display();
        System.out.println();
        System.out.println("The size of list is "+ll.size);
        ll.insert(65,5);
           ll.display();
        System.out.println();
        System.out.println("The size of list is "+ll.size);
        // ll.DeleteAtHead(10);
        // ll.display();
        // System.out.println();
        // System.out.println("The size of list is "+ll.size);

    }
}

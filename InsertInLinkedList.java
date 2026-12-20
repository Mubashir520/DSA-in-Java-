class node{
    int val;
    node next;
    node(int val){
        this.val=val;

    }
}
class Linkedlist{
    node head;
    node tail;
    int size;
    void AddAtHead(int val){
        node temp=new node(val);
        if(head==null){
            head=tail=temp;
        }
        else{
            temp.next=head;
            head=temp;
        }
        size++;
    }
    void AddAtTail(int val){
        node temp=new node(val);
        if(tail==null){
            tail=head=temp;
        }
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void insert(int val,int index){
        if(index<0 || index>size){
            System.out.print("Invalid Index");
        }
        else if(index==0) AddAtHead(val);
        else if(index==size) AddAtTail(val);
        else{
            node temp=head;
            for(int i=0;i<index;i++){
                temp=temp.next;
            }
            node t=new node(val);
            t.next=temp.next;
            temp.next=t;
            size++;
        }
    }
    void display(){
        node temp=head;
        if(temp==null){
            return;
        }
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
}
public class InsertInLinkedList {
    public static void main(String[] args) {
        Linkedlist a=new Linkedlist();
        a.AddAtHead(30);
        a.AddAtHead(20);
        a.AddAtHead(10);
        a.AddAtTail(40);
        a.AddAtTail(50);
        a.AddAtTail(60);
          System.out.println("The size of the list is: "+a.size);
           a.display();
        System.out.println();
        a.insert(35,6);
          System.out.println("The size of the list is: "+a.size);
       
      
        a.display();
    }
}

class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class LinkedList{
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
            head=tail=temp;
        }
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void insert(int val,int index){
        if(index>size || index<0){
            System.out.println("Invalid Index Entered by user");
        }
        else if(index==0) AddAtHead(val);
        else if(index==size) AddAtTail(val);
        else{
            node temp=head;
            for(int i=0;i<index;i++){
                temp=temp.next;
            }
            node newnode=new node(val);
            newnode.next=temp.next;
            temp.next=newnode;
        }

    }
    void delete(int index){
        node temp=head;
        for(int i=0;i<=index;i++){
            temp.next=temp.next.next;
        }
    }
    void display(){
        node temp=head;
        if(head==null){
            return;
        }
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }

}
public class DeleteInLinkedList {
    public static void main(String[] args) {
        LinkedList a=new LinkedList();
        a.AddAtHead(30);
        a.AddAtHead(20);
        a.AddAtHead(10);
        a.AddAtTail(40);
        a.AddAtTail(50);
        a.AddAtTail(60);
        a.insert(55,4);
         a.display();
        a.delete(5);
        a.display();
    }
    
}

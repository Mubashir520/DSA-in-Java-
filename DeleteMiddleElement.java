class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class NewLinkedList{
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
            head=tail=temp;
        }
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    Boolean search(int value){
        node temp=head;
        if(head==null){
            return false;
        }
        while(temp!=null){
            if(temp.val==value){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    void insert(int value,int index){
        if(index<0 || index>size){
            System.out.println("Invalid index");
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
    void DeleteAtHead(int val){
        if(head==null){
            System.out.println("List is empty");
        }
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
    }
    void DeleteElement(int index){
        if(index<0 || index>=size){
            System.out.println("Invalid index");
        }
        if(index==0){
            DeleteAtHead(index);
            return;
        }
        node temp=head;
        for(int i=1;i<index-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        if(index==size-1) tail=temp;
        size--;

    }
 
 
 
    // void DeleteElement(int index){
    //     node temp=head;
    //     for(int i=0;i<index-1;i++){
    //         temp=temp.next;
    //     }
    //     temp.next=temp.next.next;
    //     size--;
    // }
    // void DeleteAtTail(int index){
    //     node temp=head;
    //     if(index==size-1){
    //     for(int i=0;i<index-1;i++){
    //         temp=temp.next;
    //     }
    //     temp.next=temp.next.next;
    //     tail=temp;
    //     size--;
    // }
    // else{
    //     System.out.println("wrong tail index");
    // }
    
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
}
public class DeleteMiddleElement {
    public static void main(String[] args) {
        NewLinkedList ll=new NewLinkedList();
        ll.AddAtHead(50);
        ll.AddAtHead(40);
        ll.AddAtHead(30);
        ll.AddAtHead(20);
        ll.AddAtHead(10);
        ll.AddAtTail(60);
        ll.AddAtTail(70);
        ll.AddAtTail(80);
        ll.AddAtTail(90);
        ll.AddAtTail(100);
        // ll.insert(75,6);
        // ll.DeleteAtHead(10);
        ll.DeleteElement(0);
        // ll.DeleteAtTail(4);
        ll.display();
        System.out.println("The size of the list is : "+ll.size);
        System.out.println(ll.search(80));
    }
}

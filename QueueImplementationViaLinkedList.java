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
            head=tail=temp;
        }
        else{
           tail.next=temp;
           tail=temp;
            
        }


    }
    int remove() {
        if(head==null){
        System.out.println("queue is empty");
        }
        int x=head.val;
        head=head.next;
        return x;
    }
    int peek(){
        if(head==null){
            System.out.println("Queue is empty");
        }
        return head.val;
    }
    void display(){

        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
}
public class QueueImplementationViaLinkedList {
    public static void main(String[] args) {
      newLinkedList ll=new newLinkedList();
     
      ll.AddAtHead(10);
      ll.AddAtHead(20);
      ll.AddAtHead(30);
      ll.AddAtHead(40);
      ll.AddAtHead(50);
      ll.display();
      System.out.println(ll.peek()+" peek ");
      System.out.println();
      System.out.println(ll.remove());
      
      System.out.println();
      ll.AddAtHead(80);
      System.out.println();
      ll.display();
      System.out.println(ll.peek()+" peek ");

    }
}

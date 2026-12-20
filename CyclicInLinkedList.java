class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
public class CyclicInLinkedList {
    public static void Cyclic(node head){
        boolean flag=true;
       node slow=head;
       node fast=head;
       while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
        if(slow.val==fast.val){
        
          flag=true;
        }
       if(flag==true){

       }
    }
     
        
        }
    

    public static void main(String[] args) {
        node a=new node(10);
        node b=new node(20);
        node c=new node(30);
        node d=new node(40);
        node e=new node(50);
        node f=new node(60);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        f.next=c;
       Cyclic(a);
    }
}


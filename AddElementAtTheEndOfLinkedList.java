class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class newlinked{
    node head;
    node tail;
    void addnodetail(int val){
        node temp=new node(val);
        if(tail==null)
            head=tail=temp;
        else{
            tail.next=temp;
            tail=temp;
        }

    }
    void display(){
        node temp=head;
        if(temp==null)
            return;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
}
public class AddElementAtTheEndOfLinkedList {
    public static void print(node head){
        if(head==null)
            return;
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }

    }
    public static void main(String[] args) {
        node a=new node(10);
        node b=new node(20);
        node c=new node(30);
        node d=new node(40);
        a.next=b;
        b.next=c;
        c.next=d;
        print(a);
       newlinked nl=new newlinked();
       nl.addnodetail(50);
       nl.display();
       
    }
}

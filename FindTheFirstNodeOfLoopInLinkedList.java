class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
public class FindTheFirstNodeOfLoopInLinkedList {

    public static void findTheFist(node head){
        node slow=head;
        node fast=head;
        node b=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow){
                System.out.println(fast.val+" "+slow.val);
                break;
            }
        }
        while(b!=slow){
            b=b.next;
            slow=slow.next;

        }
        System.out.println("common node is"+b.val+" "+slow.val);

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
        findTheFist(a);
    }
}

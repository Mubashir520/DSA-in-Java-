class node{
    int val; 
    node next;
    node(int val){
        this.val=val;
    }
}
public class RemovingDuplicateElementInSortedLinkedList {
    public static void duplicat(node head){
        node i=head;
        node j=head;
        while(j!=null){
         if(j.val==i.val){
            j=j.next;
         }
         else{
            i.next=j;
            i=j;
         }
        }

    }
    public static void main(String[] args) {
        node a =new node(10);
        node b=new node(10);
        node c=new node(10);
        node d=new node(20);
        node e=new node(20);
        node f=new node(30);
        node g=new node(40);
        node h=new node(40);
        node i=new node(50);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        f.next=g;
        g.next=h;
        h.next=i;
        duplicat(a);
    }
}

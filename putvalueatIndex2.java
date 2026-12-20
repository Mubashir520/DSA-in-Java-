class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
public class putvalueatIndex2 {
    public static int get(node head,int index){
       
        for(int i=1;i<=index;i++){
            head=head.next;
        }
        return head.val;
    }
    public static void main(String[] args) {
        node a=new node(10);
        node b=new node(20);
        node c=new node(30);
        node d=new node(40);
        node e=new node(50);
        a.next=b;
        b.next=c;
        c.next=d;
        System.out.println( get(a,2));

    }
}

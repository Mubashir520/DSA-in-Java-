class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
public class Display_Linked_List_Using_Recursion {
    public static void print(node head){
      if(head==null)
        return;
    System.out.println(head.val);
    print(head.next);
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
        d.next=e;
        print(a);
    }
}

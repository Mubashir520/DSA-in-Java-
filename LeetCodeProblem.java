class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
public class LeetCodeProblem {
    
   public static void EndElementOfLinkedList(node head,int k){
   node slow=head;
   node fast=head;
   for(int i=1;i<=k;i++){
    fast=fast.next;
   }
  while(fast!=null){
    slow=slow.next;
    fast=fast.next;
  }
  System.out.println(slow.val);
}
//    public static int DeleteMiddleElement(node head){
//    if(head==null || head.next==null){
//     return -1;
//    }
//    node slow=head;
//    node fast=head.next.next;
//    while(fast!=null && fast.next!=null){
//     slow=slow.next;
//     fast=fast.next.next;
//    }
//    slow.next=slow.next.next;
//    return head.val;
//    }
    public static void display(node head){
        node temp=head;
        int size=0;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
            size++;
        }
        System.out.println();
        System.out.println(size);
       

    }
    public static void main(String[] args) {
        node a=new node(10);
        node b=new node(20);
        node c=new node(30);
        node d=new node(60);
        node e=new node(40);
         node f=new node(-5);
        node g=new node(4);
        node h=new node(16);
        node i=new node(21);
        // node e=new node(40);
        // node f=new node(60);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        f.next=g;
        g.next=h;
        h.next=i;
       EndElementOfLinkedList(a,4);
        // DeleteMiddleElement(a);
         display(a);
      
    }
}

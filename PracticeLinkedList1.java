class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}

public class PracticeLinkedList1 {
    // public static void print(node head){
       // while loop without using temp variable
    //    while(head!=null){
    //     System.out.println(head.val);
    //     head=head.next;
    //    }
       //while loop by using temp variable
    //    node temp=head;
    //    while(temp!=null){
    //     System.out.println(temp.val);
    //     temp=temp.next;
    //    }
    //now by using for loop instead of while loop
    // for(node temp=head;temp!=null;temp=temp.next){
    //     System.out.println(temp.val);
    // }
    //now by recursion
    // if(head==null)//base case
    //     return ;
    //     System.out.println(head.val);//work
    //     print(head.next);//call
       public static int print(node head,int index){
        for(int i=1;i<index;i++){
            head=head.next;
        }
        return head.val;
       }      
    // }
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
        System.out.println(print(a,3));
        
    }
}

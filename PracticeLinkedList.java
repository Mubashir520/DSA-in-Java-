class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }

}
class newlinkedList{
    node head;
    node tail;
    void AddAttail(int val){
        node temp=new node(val);
        if(head==null)
            head=tail=temp;
        else{
           tail.next=temp;
           tail=temp;
        }

    }
    void print(){
        node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }

}
public class PracticeLinkedList {
   
    public static void main(String[] args) {
       newlinkedList ll=new newlinkedList();
       ll.AddAttail(10);
    //    ll.print();
        ll.AddAttail(20);
        ll.print();
        
    }
}

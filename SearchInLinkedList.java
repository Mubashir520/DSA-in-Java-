class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class linkedlist{
    node head;
    node tail;
    int size;
    boolean search(int val){
        node temp=head;
        if(temp==null)
            return false;
        while(temp!=null){
            if(temp.val==val){
                return true;
                
            }
            temp=temp.next;
           
        }
        return false;
    }
    void addAtHead(int val){
        node temp=new node(val);
        if(head==null)
            head=tail=temp;
        else{
            temp.next=head;
            head=temp;
        }
        size++;
    }
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }

}
public class SearchInLinkedList {
    public static void main(String[] args) {
        linkedlist a=new linkedlist();
        
        a.addAtHead(10);
        a.addAtHead(20);
        a.addAtHead(30);
        a.display();
        System.out.println(a.size);
       System.out.println( a.search(10));
    //   System.out.println(get(a,2));

    }
    // public static int get(node head,int index){
    //     for(int i=1;i<index;i++){
    //         head=head.next;
    //     }
    //     return head.val;
    // }
}

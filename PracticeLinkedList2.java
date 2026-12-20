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
            if(temp.val==val)  return true;
             temp=temp.next;
            
        }
        return false;

    }
   void AddAtHead(int val){
    node temp=new node(val);
    if(head==null){
        head=tail=temp;
    }
    else{
        temp.next=head;
        head=temp;
    }
    size++;
   }
   void AddAttail(int val){
    node temp=new node(val);
    if(head==null){
        head=tail=temp;
    }
    else{
        tail.next=temp;
        tail=temp;
    }
    size++;
   }
   void deleteAtHead(int val){
   
    if(head==null){
        System.out.println("list is empty");
    }
    else{
        head=head.next;
    }
    if(head==null){
        tail=null;
    }
    size--;
   }
   void display(){
    node temp=head;
   if(temp==null){
    System.out.println("Linked list is empty");
   }
   while(temp!=null){
    System.out.println(temp.val);
    temp=temp.next;
   }
   }
}
public class PracticeLinkedList2 {
    // public static void display(node head){
    //   for(node temp=head;temp!=null;temp=temp.next){
    //     System.out.print(temp.val+" ");
    //   }

    // }
    public static void main(String[] args) {
      linkedlist a=new linkedlist();
      a.AddAtHead(10);
       a.AddAtHead(20);
      
       a.AddAttail(30);
    //    a.deleteAtHead(20);
      System.out.println(a.size);
        // display(a);
        a.display();
        // int index=2;
       System.out.println(a.search(50));
    }
}

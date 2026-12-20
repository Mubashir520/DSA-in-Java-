class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class newLinkedList{
    node head;
    node tail;
    int len;
    int peek(){
        return head.val;
    }

    void AddAtHead(int val){
        node temp=new node(val);
     if(len==0) head=temp;
     else{
        temp.next=head;
        head=temp;
     }

    }
    int pop(){
        int x=head.val;
        head=head.next;
        return x;
    }
    int size(){
        return len;
    }
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }

}
public class AddingElementsInLinkedListLikeInStacks {
    public static void main(String[] args) {
        newLinkedList a=new newLinkedList();
        a.AddAtHead(10);
        a.AddAtHead(20);
        a.AddAtHead(30);
        a.AddAtHead(40);
        a.display();
        System.out.println(a.peek());
        System.out.println(a.pop());
        System.out.println(a.size());
        a.display();
    }
}

class node{
    int val;
    node next;
    node(int val){
        this.val=val;
    }
}
class MyQueue{
    node head;
    node tail;
    int size;
    void Add(int val){
        node temp=new node(val);
        if(tail==null){
            head=tail=temp;
        }
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    int peek(){
        if(size==0){
          System.out.println("queue is empty");
          return -1;
        }
        return head.val;
    }
    int remove(){
        if(size==0){
            System.out.println("Queue is empty");
            return -1;
        }
        int x=head.val;
        head=head.next;
        size--;
        return x;  
    }
    int size(){
        return size;
    }
    void display(){
        node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();

    }
    

}
public class QueueUsingLinkedList {
    public static void main(String[] args) {
        MyQueue q=new MyQueue();
        q.Add(10);
        q.Add(20);
        q.Add(30);
        q.Add(40);
        q.Add(50);
        q.Add(60);
        q.display();
        System.out.println("the size of queue is "+q.size);
        q.Add(80);
        q.display();
        q.Add(90);
        q.display();
        System.out.println(q.peek());
        q.remove();
        q.display();
        System.out.println("the size of queue is "+q.size);
        System.out.println(q.peek());

    }
    
}

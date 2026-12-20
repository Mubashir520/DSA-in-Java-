class CircularQueue{
    int [] arr;
    CircularQueue(int  capacity){
        arr=new int[capacity];
    }
    int f=0;
    int r=0;
    int size=0;
    void add(int val){
        if(size==arr.length){
            System.out.println("Queue is Full");
            return;
        }
        arr[r]=val;
        r++;
        if(r==arr.length){
            r=0;
        }
        size++;
    }
    int peek(){
        if(size==0){
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[f];
    }
    int remove(){
        if(size==0){
            System.out.println("Queue is Empty");
            return -1;
        }
        int frontval=arr[f];
        f++;
        if(f==arr.length){
            f=0;
        }
        size--;
        return frontval;
    }
    void display(){
        if(size==0){
            return;
        }
        if(f>=r){
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
            for(int i=0;i<r;i++){
                System.out.print(arr[i]+" ");
            }
        }
        else{
            for(int i=f;i<r;i++){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
public class ArrayImplementationUsingQueue3 {
    public static void main(String[] args) {
        CircularQueue q=new CircularQueue(5);
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        System.out.println(q.remove());
        System.out.println(q.peek());
        q.display();
    }
}

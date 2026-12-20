import java.util.Scanner;

class CircularQueue{
    int [] arr;
    CircularQueue(int size){
        arr=new int[size];
    }
    int f=0;
    int r=0;
    int size=0;
    void add(int val){
        if(size==arr.length){
            System.out.println("Queue is full");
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
            System.out.println("Queue is empty");
        }
        return arr[f];
    }
    int remove(){
        if(size==0){
            System.out.println("Queue is empty");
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
        if(size==0)
          System.out.println("first add something");
        if(f>=r){
            for(int i=f;i<arr.length;i++){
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
public class ArrayImplementationViaQueue {
    public static void main(String[] args) {
        CircularQueue q=new CircularQueue(5);
        q.add(10);
       
        System.out.print(q.remove());
        System.out.println();
        q.display();
        System.out.println(q.peek());
    }
}

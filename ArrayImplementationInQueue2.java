class MyArray{
    int [] arr;
    MyArray(int val){
        arr=new int[val];
    }
    int f=0;//front
    int r=0;//rear
    int size=0;
    void add(int val){
        if(size==arr.length){
            System.out.println("Queue is full");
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
    int size(){
        return size;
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
public class ArrayImplementationInQueue2 {
    public static void main(String[] args) {
        MyArray q=new MyArray(5);
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
     
       q.display();
        
    }
}

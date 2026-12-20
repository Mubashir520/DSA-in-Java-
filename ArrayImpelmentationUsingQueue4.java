class MyArray{
    int [] arr;
    MyArray(int val){
        arr=new int[val];
    }
    int f=0;
    int r=0;
    int size=0;
    void add(int val) {
      if(size==arr.length){
        System.out.print("Queue is Full");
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
            System.out.println("First Add Something ");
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
public class ArrayImpelmentationUsingQueue4 {
    public static void main(String[] args) {
        MyArray q=new MyArray(5);
        q.add(100);
        q.add(200);
        q.add(300);
        q.add(400);
        q.add(500);
        q.add(600);
        q.display();
    }
}

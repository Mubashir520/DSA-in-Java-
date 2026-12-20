class CircularQueue {
    int[] arr;

    CircularQueue(int capacity) {
        arr = new int[capacity];
    }

    int f = 0;
    int r = 0;
    int size = 0;

    void Add(int val) {
        if (size == arr.length) {
            System.out.println("Queue is full");
            return;
        }
        arr[r] = val;
        r++;
        if (r == arr.length) {
            r = 0;

        }
        size++;
    }

    int remove() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        int frontval = arr[f];
        f++;
        if (f == arr.length)
            f = 0;
        size--;
        return frontval;
    }

    int peek() {
        if (size == 0) {
            System.out.println("Queue is empty");
        }
        return arr[f];
    }

    void display() {
        if (size == 0)
            return;
        if (f >= r) {
            for (int i = f; i < arr.length; i++) {//front to end
                System.out.print(arr[i] + " ");
            }
             for(int i=0;i<r;i++){// 0 to rear-1
            System.out.print(arr[i]+" ");
        }
        } else {
            for (int i = f; i < r; i++) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }
}

public class ArrayImplementationUsingQueue {
    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(5);
        q.Add(10);
        q.Add(20);
        q.Add(30);
        q.Add(40);
        q.Add(50);
        q.display();
        System.out.println(q.peek());
        q.remove();
        q.remove();
        System.out.println(q.peek());
        q.display();
        q.Add(60);
        q.Add(70);
        q.display();
        // int [] a=q.arr;
        // for(int ele:a)
        //     System.out.print(ele+" ");

    }
}

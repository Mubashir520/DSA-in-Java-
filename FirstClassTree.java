
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
  
}
public class FirstClassTree {
    public static void main(String[] args) {
        //        1
        //      /   \
        // LN  2     3 RN
        //    / \   / \
        //   4   5 6   7
        // our tree must be look like this after printing
        // here LN represents left node and RN represents right node 
        

        Node a=new Node(1);
        Node b=new Node(2);
        Node c=new Node(3);
        Node d=new Node(4);
        Node e=new Node(5);
        Node f=new Node(6);
        Node g=new Node(8);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        c.left=f;
        c.right=g;
        display(a);
    }
    public static void display(Node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);

    }
}

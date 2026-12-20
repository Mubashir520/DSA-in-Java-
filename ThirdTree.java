class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}

public class ThirdTree {
    public static void main(String[] args) {
        //our tree is like this 
        //               4
        //            /      \
        //          5          2
        //       /     \     /     \
        //      N      N    3       1
        //                /   \    / \
        //              6      7  N   N
        //Here N represents Null means this node has no further val
        //code output must be like this 4 5 2 3 6 7 1 
        node a=new node(4);
        node b=new node(5);
        node c=new node(2);
        node e=new node(3);
        node f=new node(1);
        node g=new node(6);
        node h=new node(7);
        a.left=b;
        a.right=c;
        c.left=e;
        c.right=f;
        e.left=g;
        e.right=h;
        display(a);
    }
    public static void display(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
}

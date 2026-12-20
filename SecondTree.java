
class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class SecondTree {
    public static void main(String[] args) {
        //our code output must be like that 3 4 -1 1 2 6 9 
        //               3
        //            /     \
        //    LN    4         2 RL
        //        /   \     /   \
        //      -1     1   6     9
        //LN represents left node 
        //RN represnts right node

        node a=new node(3);
        node b=new node(4);
        node c=new node(2);
        node d=new node(-1);
        node e=new node(1);
        node f=new node(6);
        node g=new node(9);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        c.left=f;
        c.right=g;
        display(a);
    }
    public static void display(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
}

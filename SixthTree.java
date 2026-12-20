class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class SixthTree {
    public static void main(String[] args) {
        // Our tree is look like this 
        //                        12 
        //                    /        \
        //                  10          20
        //                /    \        / \
        //               9    11       12  N
        //              / \  /  \     /  \
        //             N  N  10 N     N   12
        //here N represents the null node 
        node a=new node(12);
        node b=new node(10);
        node c=new node(20);
        node d=new node(9);
        node e=new node(11);
        node f=new node(10);
        node g=new node(12);
        node h=new node(12);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        e.left=f;
        c.left=g;
        g.right=h;
        display(a);
        System.out.println();
        System.out.println("The size of the tree is "+size(a));
        System.out.println("The sum of the tree is "+sum(a));
        System.out.println("The product of the tree is "+product(a));
    }
    public static void display(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
    public static int size(node root){
        if(root==null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    public static int sum(node root){
        if(root==null) return 0;
        return root.val+sum(root.left)+sum(root.right);
    }
    public static int product(node root){
    if(root==null) return 1;
    return root.val*product(root.left)*product(root.right);
    }
}

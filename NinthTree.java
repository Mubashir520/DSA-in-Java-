class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class NinthTree {
    public static void main(String[] args) {
        //                       1
        //                 /            \
        //            2                     3
        //        /      \               /     \
        //       4        5             6       7 
        //     /   \    /   \         /   \   /   \
        //    8    9   10   11       N    12 14    N
        //   / \  / \ /  \ /  \          / \ / \
        //  N  N N  N N  N N  N         N  N N N
        node a=new node(1);
        node b=new node(2);
        node c=new node(3);
        node d=new node(4);
        node e=new node(5);
        node f=new node(6);
        node g=new node(7);
        node h=new node(8);
        node i=new node(9);
        node j=new node(10);
        node k=new node(11);
        node l=new node(12);
        node m=new node(14);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        c.left=f;
        c.right=g;
        d.left=h;
        d.right=i;
        f.right=l;
        g.left=m;
        e.left=j;
        e.right=k;
        display(a);
        System.out.println();
        System.out.println("The Size of the Tree is "+size(a));
        System.out.println("The Sum of the Tree is "+sum(a));
        System.out.println("The Product of the Tree element is "+product(a));
        System.out.println("The Levels in the tree is "+Levels(a));
        System.out.println("The Max value in the tree is "+max(a));
        System.out.println("The Min value in the tree is "+min(a));
    }
    // These are all the examples of the DFS(DEPTH FIRST SEARCH)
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
    public static long product(node root){
        if(root==null) return 1;
        return root.val*product(root.left)*product(root.right);
    }
    public static int Levels(node root){
        if(root==null) return 0;
        return 1+Math.max(Levels(root.left),Levels(root.right));
    }
    public static int max(node root){
        if(root==null) return Integer.MIN_VALUE;
        return Math.max(root.val,Math.max(max(root.left),max(root.right)));
    }
    public static int min(node root){
        if(root==null) return Integer.MAX_VALUE;
        return Math.min(root.val,Math.min(min(root.left),min(root.right)));
    }


}

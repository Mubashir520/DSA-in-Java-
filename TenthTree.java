class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class TenthTree {
    public static void main(String[] args) {
        node a=new node(11);
        node b=new node(6);
        node c=new node(19);
        node d=new node(4);
        node e=new node(8);
        node f=new node(17);
        node g=new node(43);
        node h=new node(5);
        node i=new node(10);
        node j=new node(31);
        node k=new node(49);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        d.right=h;
        e.right=i;
        c.left=f;
        c.right=g;
        g.left=j;
        g.right=k;
        display(a);
        System.out.println();
        //PreOrder
        PreOrder(a);
        System.out.println();
        //InOrder
        InOrder(a);
        System.out.println();
        //PostOrder
        PostOrder(a);
        System.out.println();
        System.out.println("The Size of the Tree is "+size(a));
        System.out.println("The sum of the Tree is "+sum(a));
        System.out.println("The product of the tree element is "+product(a));
        System.out.println("The levels in the tree is "+Levels(a));
        System.out.println("The maximum value in the tree is "+max(a));
        System.out.println("The minimum value in the tree is "+min(a));
    }
    public static void display(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
     public static void PreOrder(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        PreOrder(root.left);
        PreOrder(root.right);
    }
     public static void InOrder(node root){
        if(root==null) return;
        InOrder(root.left);
        System.out.print(root.val+" ");
        InOrder(root.right);
    }
     public static void PostOrder(node root){
        if(root==null) return;
        PostOrder(root.left);
        PostOrder(root.right);
        System.out.print(root.val+" ");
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

class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class SeventhTree {
    public static void main(String[] args) {
        node a=new node(10);
        node b=new node(20);
        node c=new node(30);
        node d=new node(40);
        node e=new node(50);
        node f=new node(60);
        node g=new node(70);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        c.left=f;
        c.right=g;
        System.out.println("the maximum element in the tree is "+max(a));
         System.out.println("the minimum element in the tree is "+min(a));
         System.out.println("The product of the Tree element  is "+product(a));
    }
    public static int max(node root){
        if(root==null) return Integer.MIN_VALUE;
        return Math.max(root.val,Math.max(max(root.left),max(root.right)));
    }
    public static int min(node root){
        if(root==null) return Integer.MAX_VALUE;
        return Math.min(root.val,Math.min(min(root.left),min(root.right)));
    }
    public static long product(node root){
        if(root==null) return 1;
        return root.val*product(root.left)*product(root.right);
    }
}

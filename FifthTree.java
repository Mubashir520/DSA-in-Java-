class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}

public class FifthTree {
    public static void main(String[] args) {
        //                                 1
        //                         /                \
        //                   2                          3
        //               /       \                  /       \
        //           4              5           10             11
        //        /      \             \           \              \
        //      6         7             8           13             12 
        //    /   \     /   \         /   \       /    \          /   \   
        //   N    N     N    N       9     N     14     15       N    N 
        //                           /         /   \   /  \
        //                          N         N    16 N     N
        // Here N represents Null 
        //code output will be 1 2 4 6 7 5 8 9 3 10 13 14 16 15 11 12
        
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
        node l=new node(13);
        node m=new node(14);
        node n=new node(15);
        node o=new node(16);
        node q=new node(12);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        d.left=f;
        d.right=g;
        e.right=h;
        h.left=i;
        c.left=j;
        c.right=k;
        j.right=l;
        l.left=m;
        l.right=n;
        m.right=o;
        k.right=q;
        display(a);
        System.out.println();
        System.out.println("the size of the tree is "+size(a));
         System.out.println("the sum of the tree is "+sum(a));
         System.out.println("the product  of the tree is "+product(a));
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

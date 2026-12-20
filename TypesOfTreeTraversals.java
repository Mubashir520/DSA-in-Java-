class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class TypesOfTreeTraversals{
    public static void main(String[] args) {
        //             1
        //         /       \ 
        //       2           3 
        //     /   \       /   \
        //    4     5     6     7 
        //   / \  /  \   / \   / \
        //  8   9 10 11 12 13 14 15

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
        node m=new node(13);
        node n=new node(14);
        node o=new node(15);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        c.left=f;
        c.right=g;
        d.left=h;
        d.right=i;
        e.left=j;
        e.right=k;
        f.left=l;
        f.right=m;
        g.left=n;
        g.right=o;
        //Types of Tree Traversal
        //1:- PreOrder: NODE LEFT RIGHT
        //2:- InOrder:  LEFT NODE RIGHT
        //3:- PostOrder: LEFT RIGHT NODE
        PreOrder(a);
        System.out.println();
        InOrder(a);
        System.out.println();
        PostOrder(a);
    }
    public static void PreOrder(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        PreOrder(root.left);
        PreOrder(root.right);
    }
    public static void InOrder(node root){
        if(root==null) return ;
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
}
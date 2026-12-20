class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class MultipleOfnonzeroValues {
    public static void main(String[] args) {
        //        5 
        //     /     \
        //    3       0
        //   / \     / \
        //  2       4   5
        //   \
        //   4
        node a=new node(5);
        node b=new node(3);
        node c=new node(0);

        node d=new node(2);
        node e=new node(4);
        node f=new node(4);
        node g=new node(5);

        a.left=b;
        a.right=c;
        b.left=d;
        d.right=e;
        c.left=f;
        c.right=g;
        System.out.println("The product of non-zero values is "+product(a));
    }
    public static int product(node root){
        if(root==null) return 1;
       int left=product(root.left);
       int right=product(root.right);
       if(root.val==0) return left*right;
       return root.val*left*right;
    }
}

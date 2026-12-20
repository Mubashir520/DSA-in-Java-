class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class EigththTree {
    public static void main(String[] args) {
        //                      8
        //                 /         \
        //             3                 10
        //          /     \            /    \
        //        1         6         N     14
        //      /   \     /   \            /  \
        //     N    N    4     7          13   N
        //              / \   / \        /  \
        //             N  N  N  N       N   N 
        // Here N represents the null 
        node a=new node(8);
        node b=new node(3);
        node c=new node(10);
        node d=new node(1);
        node e=new node(6);
        node f=new node(4);
        node g=new node(7);
        node h=new node(14);
        node i=new node(13);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        e.left=f;
        e.right=g;
        c.right=h;
        h.left=i;
        display(a);
        System.out.println();
        System.out.println("The sum of tree is "+sum(a));
        System.out.println("The size of the tree is "+size(a));
        System.out.println("The product of the tree is "+product(a));
        System.out.println("The maximum value in the tree is "+max(a));
        System.out.println("The minimum value in the tree is "+min(a));
        }
        public static void display(node root){
            if(root==null) return;
            System.out.print(root.val+" ");
            display(root.left);
            display(root.right);
        }
        public static int sum(node root){
            if(root==null) return 0;
            return root.val+sum(root.left)+sum(root.right);
        }
        public static int size(node root){
            if(root==null) return 0;
            return 1+size(root.left)+size(root.right);
        }
        public static int product(node root){
            if(root==null) return 1;
            return root.val*product(root.left)*product(root.right);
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

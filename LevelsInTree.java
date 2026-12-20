class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class LevelsInTree {
    public static void main(String[] args) {
        //                       1<-------Level 1
        //                  /          \
        //              2                 3<--------------Level 2
        //           /    \             /   \
        //         4       N           5     6<------------Level 3
        //        / \                 / \   / \
        //       7  N<------Level 4  N   N N   N
        //      / \
        //     8   N<--------------Level 5 
        //This tree contains 5 levels
        node a=new node(1);
        node b=new node(2);
        node c=new node(3);
        node d=new node(4);
        node e=new node(5);
        node f=new node(6);
        node g=new node(7);
        node h=new node(8);
        a.left=b;
        a.right=c;
        b.left=d;
        d.left=g;
        g.left=h;
        c.left=e;
        c.right=f;
        display(a);
        System.out.println();
        System.out.println("The levels in tree is "+ Levels(a));
    }
    public static int Levels(node root){
        if(root==null) return 0;
        return 1+Math.max(Levels(root.left),Levels(root.right));
    }
    public static void display(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
}


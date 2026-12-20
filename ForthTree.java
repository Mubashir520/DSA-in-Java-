class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}

public class ForthTree {
    public static void main(String[] args) {
        //our tree is like this 
        //                    8
        //                /        \
        //            3                10
        //         /     \          /      \
        //       2         6       N          12
        //     /   \     /   \             /       \
        //    1    N    9    7            11        N
        // N represents Null
        // code output will be 8 3 2 1 6 9 7 10 12 11

        
        node a=new node(8);
        node b=new node(3);
        node c=new node(10);
        node d=new node(2);
        node e=new node(6);
        node f=new node(1);
        node g=new node(9);
        node h=new node(7);
        node i=new node(12);
        node j=new node(11);
        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        d.left=f;
        e.left=g;
        e.right=h;
        c.right=i;
        i.left=j;
        display(a);
    }
    public static void display(node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
}

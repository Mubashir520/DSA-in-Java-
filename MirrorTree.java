class node{
    int val;
    node left;
    node right;
    node(int val){
        this.val=val;
    }
}
public class MirrorTree {
    public static void main(String[] args) {
        //     1
        //   /   \
        //  2     3
        // after mirror it will be look like like this 
        //     1
        //   /   \
        //  3     2

        node a=new node(1);
        node b=new node(2);
        node c=new node(3);
        swap(a);
    }
    public static void swap(node root){
        if(root==null) return;
        
        
        node temp=root.left;
        root.left=root.right;

        root.right=temp;
       
        swap(root.left);
        swap(root.right);
    }
}

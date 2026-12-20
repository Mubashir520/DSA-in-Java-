public class Recursion {
    public static void main(String[] args) {
        int n=10;
        basicRecursion(n);
    }
    public static void basicRecursion(int a){
        if(a==1){
            return;
        }
        System.out.println(a);
        basicRecursion(a-1);
        System.out.println(a);
    }
}

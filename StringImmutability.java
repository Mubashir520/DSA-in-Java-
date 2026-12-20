public class StringImmutability {
    public static void main(String[] args) {
        String s="Bishal";
        System.out.println(System.identityHashCode(s));
        System.out.println((s.substring(0,3)+'m'+s.substring(4)));
        
    }
}

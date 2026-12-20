public class InterningAndNewKeyword {
    public static void main(String[] args) {
        // String s="Mubashir";
        // s="Waheed";
        // System.out.println(s);
        String s="GudduBahia";
        
        String t=s;//pointing at the same memory 
        String x=new String(s);//new memory allocation for string x with the value of s it has already stored 
        System.out.println(s);
        System.out.println(t);
        System.out.println(System.identityHashCode(s));
        System.out.println(System.identityHashCode(t));
       


    }
}

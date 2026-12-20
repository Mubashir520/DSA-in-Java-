import java.math.BigInteger;
import java.util.ArrayList;

public class FactorialOfLargeNumbers {
    public static void main(String[] args) {
        ArrayList<Integer>arr=new ArrayList<>();
        int n=5;
        BigInteger fact=BigInteger.ONE;
        for(int i=1;i<=n;i++){
            fact=fact.multiply(BigInteger.valueOf(i));
        }
       String s=fact.toString();
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
       int val=Character.getNumericValue(ch);
       arr.add(val);
       }
      System.out.println(arr);
    }
}

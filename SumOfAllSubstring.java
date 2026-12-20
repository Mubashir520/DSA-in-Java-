public class SumOfAllSubstring {
    public static void main(String[] args) {
        String s="6759";
        int sum=0;
        // for(int i=1;i<=s.length();i++){
        //     System.out.println(s.substring(0, i));
        // }
      for(int i=0;i<s.length();i++){
        for(int j=1+i;j<=s.length();j++){
            System.out.println(s.substring(i, j));
           int n=Integer.parseInt(s.substring(i,j));
           sum+=n; 
        }
      }
      System.out.println(sum);
    }
}

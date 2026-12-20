public class ReverseWord {
    public static void main(String[] args) {
        String s="i.like.this.program.very.much";
        System.out.println(reverse(s));
    }
    public static String reverse(String s){
        char [] arr=s.toCharArray();
        int i=0;
        int j=arr.length-1;
        while(i<j){
            char ch=arr[i];
            arr[i]=arr[j];
            arr[j]=ch;
            i++;
            j--;
        }
        return new String(arr);
    }
}

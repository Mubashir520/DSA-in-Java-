public class ReverseStringBuilder1 {
    public static void main(String[] args) {
        String s="Mubashir";
        StringBuilder sb=new StringBuilder(s);
        sb.append("Waheed");
        System.out.println(sb);
        sb.reverse();//reverse the string
        System.out.println(sb);
        System.out.println(sb.deleteCharAt(13));//it will delete the value at the index that we will give 
        System.out.println(sb.delete(0,4));//it will delete the characters from the string at the given range 
        System.out.println(sb.insert(4,"String"));//it will insert the string at the index where we want
    }
}

public class StringBuilderInString {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder();
        System.out.println(sb.length()+" "+sb.capacity());//by default it have capacity of 16 characters
        StringBuilder x=new StringBuilder("Mubashirwaheed");
        System.out.println(x.length()+" "+x.capacity());
        // StringBuilder sb=new StringBuilder("Mubashir");
        // System.out.println(sb.length()+" "+sb.capacity());
        // System.out.println(sb);
        // // sb.setCharAt(0, 'W');
        // // System.out.println(sb);
        // sb.append("Waheed");
        // System.out.println(sb);
        // System.out.println(sb.length()+" "+sb.capacity());
        StringBuilder s=new StringBuilder(8);
        System.out.println(s.length()+" "+s.capacity());
        s.append("Mubashir");
        System.out.println(s);
        System.out.println(s.length()+" "+s.capacity());
        s.append("Waheed");
        System.out.println(s);
        System.out.println(s.length()+" "+s.capacity());
        s.setCharAt(1, 'B');//with the help of this function we can replace the specific character with another character like i have a string s="Mubashirwaheed" so if i write s.setcharAt(index:1,char:'B'); it will set character B at index 1 in original string and the output will be MBbashirwaheed 
        System.out.println(s);
        //Reverse string builder
        
    }
}

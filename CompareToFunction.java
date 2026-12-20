public class CompareToFunction {
    public static int compareto(String a,String b){
        if(a.length()==b.length()){
            int i=0;
            int j=0;
            if(a.charAt(i)==b.charAt(j)){
                i++;j++;
            }
            else if(a.charAt(i)!=b.charAt(j)){
                char ch=a.charAt(i);
                char ch1=b.charAt(j);
                if((int)ch>(int)(ch1)){
                    return (int)ch-(int)ch1;
                }
                else{
                    return (int)ch1-(int)ch;
                }
            }
        }
        else if(a.length()!=b.length()){
            int i=0;
            int j=0;
            if(a.charAt(i)!=b.charAt(j)){
                char ch=a.charAt(i);
                char ch1=b.charAt(j);
                if((int)ch>(int)(ch1)){
                    return (int)ch-(int)ch1;
                }
                else{
                    return (int)ch1-(int)ch;
                }
        }
    }
    return -1;
}
    public static void main(String[] args) {
        String a="Xubashir";
        String b="Mubashir";
        System.out.println(compareto(a,b));

    }
}

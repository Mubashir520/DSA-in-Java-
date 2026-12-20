public class PlusOperatorOnString {
    public static void main(String[] args) {
        String a="Mubashir";
        String b="Waheed";
        System.out.println(a+b);
        a+=b;
        System.out.println(a);
        // a+='\n';//it adds next line 
        a+=b;// adding b string with a string
        System.out.println(a);
        a+=345678;//adding integer in string a //output will be MubashirWaheedWaheed345678
        a+='a';//adding character in string a //output will be MubashirWaheedWaheed345678a
        System.out.println(a.getClass().getSimpleName());
        int c=10;
        System.out.println(c); 
        System.out.println('A'+10+20+'c'+"Raghav");
        System.out.println(10+"Raghav"+20+'c');
        //output will be raghav1020 because we come from left side so the first element from the left side is raghave then 10 and 20 raghav is string then we are adding 10 so raghav+10=raghav10 then we are adding 20 so it becomes raghav10+20=raghav1020
    }
}

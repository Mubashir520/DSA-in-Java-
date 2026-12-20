public class EqualsToMethodInString {
    public static void main(String[] args) {
        String s="Mubashir";
        String m="waheed";
        System.out.println(s==m);//false//this method is used to compare the address of variables in which the strings are stored if the both variables have same memory address then this method return true like String s="Mubashir" we have a variable s and the string is stored in it is "Mubashir" then i do String m=s; means m is pointing to s so m and s both are pointing on same string so their memory address is also same then this functions return true
        String n=s;
        System.out.println(s==n);//true both are pointing on the same memory refernce 
        String s1="Mubashir";
        System.out.println(s.equals(s1));//true//this equal method check the characters of both strings if both have equal length and have same character then this function returns true but if the both strings have different length and different character then this function returns false
        String a="Mubashir";
        String b="Mubashir";
        System.out.println(a.equals(b));//true
        String c="Ali";
        String d="Murtaza";
        System.out.println(c.equals(d));//false becuase both the string have unequal length as well as different characters is sotored in both string

    }
}

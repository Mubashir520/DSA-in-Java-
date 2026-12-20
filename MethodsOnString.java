public class MethodsOnString {
    public static void main(String[] args) {
        String s="Mubashir Waheed";
        System.out.println(s.indexOf(" "));// it will return the index value of that character that we are given to it from the given string 
        System.out.println(s.charAt(4)); //it will return the character of that index that we are given to it 
        System.out.println(s.indexOf("a"));//it will return the index of first a where it is occuring the other a index will not be returned for that we use LastindexOf function
        System.out.println(s.lastIndexOf("a"));//it will return the index of last a where it is occured like in the example of mubashir waheed the last occurance of a is in waheed word 
        System.out.println(s.toLowerCase());//it will convert the uppercase characters into lowercase characters 
        System.out.println(s.toUpperCase());//it will convert all the lowercase characters to uppercase characters
        String x="harshita";
        System.out.println(x.contains("harsh"));//in contains function we give substring as a input in the function and the function check whether the substring is present in the given string or not if it present it will reuturn true if it is not present it will return false like here "harsh" contains in harshita so it will return true  but if i write "harshh" it will return false
        System.out.println(s.startsWith("M"));//it check the first character of the string if it is matched it return true otherwise it return false
        System.out.println(s.endsWith("d"));//it check the end character of the string if it is matched it returns true otherwise it returns false
        String m="Waheed";
        char [] arr=m.toCharArray();
        for(char ele:arr){
            System.out.print(ele);
        }
    }
}

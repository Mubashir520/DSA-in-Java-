public class MethodsOfString {
    public static void main(String[] args) {
        String x="Mubashir";
        System.out.println(x.replace("M","W"));//this is replacement method which is used to replace or change strings into new strings
        String m=x.replace("W", "M");
        System.out.println(m);
        char [] arr=x.toCharArray();//this methods convert the string into character array like after applying this method the above string is now stored in array as ['M','u','b','a','s','h','i','r'] now we can access the characters of array by using index now we can run loop on arr which was not possible in the case of string 
        arr[0]='w';//we can now directly change the characters but in the case of string it is not possible
        x[0]='W';//here x is the original string variable and 0 indicating the index value and we want to replace the character that is already placed on index 0 which is M and we want to replace it with w which is not possible because string is immutable 

        System.out.println(arr);
        
    }
}

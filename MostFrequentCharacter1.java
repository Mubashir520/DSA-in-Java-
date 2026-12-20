import java.util.Arrays;

public class MostFrequentCharacter1 {
    public static void main(String[] args) {
        String s="character";
        char [] arr=s.toCharArray();
        Arrays.sort(arr);
        int i=0;
        int j=0;
        int length=0;
        int maxchar=' ';
        while(i<arr.length){
            if(arr[i]==arr[j]){
                length++;
                i++;
                j++;
            }
            
        }
    }
}

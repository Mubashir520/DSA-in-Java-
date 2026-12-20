import java.util.Scanner;
public class bubbleosrt {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int []array={1,2,3,4,5,6,7,8,9};
        int targetvalue=11;
        int n=-1;
        for(int i=0;i<array.length;i++){
          for(int j=i+1;j<array.length-1;j++){
                if(array[i]+array[j]==targetvalue){
                    System.out.print("yes the target is found in the array"+array[i]+" "+array[j]);  
                     n=1;
                    return ;
                
                }
            }
            
        }
        if(n==-1){
            System.out.println("the target is not exist");
        }
        // int [] array={8,7,6,5,4,3,1,2};
        // for(int i=0;i<array.length-1;i++){
        //     int minindex=i;
        //     for(int j=i;j<array.length;j++){
        //         if(array[j]<array[minindex]){
        //             minindex=j;
        //         }
        //     }
        //     int temp=array[i];
        //     array[i]=array[minindex];
        //     array[minindex]=temp;
        // }
        // System.out.println(array.length);
        // for(int i=0;i<array.length-1;i++){
        // for(int j=0;j<array.length-1;j++){
        //     if(array[j]>array[j+1]){
        //         int temp=array[j];
        //         array[j]=array[j+1];
        //         array[j+1]=temp;
        //     }
        // }

        // }
        System.out.println("the sorted array is:");
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+ " ");
        }
    }
}

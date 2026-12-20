public class MinimumAndMaximum {
    public static void main(String[] args) {
     int [] a={11,7,1,13,21,3,7,3};
     int [] b={11,3,7,1,7};
     for(int i=0;i<a.length-1;i++){
        for(int j=0;j<a.length;j++){
            if(a[i]<a[j]){
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            }
        }
     }
     for(int i=0;i<a.length;i++){
        System.out.print(a[i]+" ");
     }
    
    
}
}

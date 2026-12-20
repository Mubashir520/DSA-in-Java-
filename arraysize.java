class StudentData{
    String name;
    int rollno;
    int [] marks;
    StudentData(int s){
        marks=new int[s];
    }
    void print(){
      for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]);
         }
    }
}
public class arraysize {
    public static void main(String[] args) {
         StudentData s=new StudentData(3);// 3 size ki array
         StudentData s1=new StudentData(4);//4 size ki array
         s.marks[0]=45;
         s.marks[1]=49;
         s.marks[2]=56;
         s1.marks[0]=59;
         s1.marks[1]=87;
         s1.marks[2]=86;
         s1.marks[3]=65;
         s.print();
         System.out.println();
         s1.print();
    }
   

}

class car{
    int seats;
    String name;
    double length;
    car(){//default constructor

    }
    car(int s,String n,double d){// parameterised coonstructor 
        seats=s;
        name=n;
        length=d;

    }
//construcoter overloading mtlb yaa ka 2 ya 2 sy zyda constructors ko use krna same ma jast abhi default aur parameterised use ho rhy hai
void print(){
    System.out.println(seats+" "+name+" "+length);
}
}
public class constructoroverloading {
    public static void main(String args[]){
        car c=new car(5,"kia sonet",4.6);
        c.print();
        car c1=new car(4,"lord alto",4.2);
        c1.print();
        car c3=new car();// iss ko ab hum use nai kr skty kiu iss ki jagha par parameterised aa chuka hai agr iss ko use krna hai to hamhy default coonstructor ko use krna pry ga
        c3.seats=4;
        c3.print();
    }
}

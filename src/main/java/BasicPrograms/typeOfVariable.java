package BasicPrograms;

public class typeOfVariable     {
    int a=10,b=20;//instance variable
    static int c=5,d; //static variable

    public static void main(String[] args) {
        //Type of variable:local,instance and static variables
        typeOfVariable obj=new typeOfVariable();
        obj.method1(); //calling instance method;
        method2(); //calling static method directly without creating object
    }
    public void method1(){ //instance method
        a=5;
        b=8; //instance variable as its already defined as instance
        int pro=a*b*c; //pro is a local variable sonly accessible to this method1
        System.out.println("Value of pro is"+pro);
    } //ctrl+alt+L
    public static void method2(){  //static method only uses static variables
        int sum=c+d;
        System.out.println("Value of sume is "+sum);
        System.out.println("Value of c is"+c);
        System.out.println("value of d is "+d);

    }
}

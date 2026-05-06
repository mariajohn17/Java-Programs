package typesOfMethods;

public class types {
    public static void main(String[] args) {

        //calling first type
        sum();
        //calling second type
        sum1(10,20);
        //calling third type
        int sum=sum2();
        System.out.println("sum "+sum);
        //calling fourth type
        int sum3=sum3(10,20); //actual parameters
        System.out.println("sum "+sum3);

    }
    //1.Method without return type and without parameters
    public static void sum(){
        int a=10;
        int b=20;
        int sum=a+b;
        System.out.println("sum is "+sum);


    }
   // 2.Method without return type and with parameter
   public static void sum1(int a,int b){ //formal parameter
        int sum=a+b;
        System.out.println("sum is "+sum);
    }
     //3.Method with return type and without parameters
    public static int sum2(){
        int a=10;
        int b=20;
        int sum=a+b;
        return sum;

    }
    //4.Method with return type and with parameters
    public static int sum3(int a,int b){
        int sum=a+b;
        return sum;
    }

}

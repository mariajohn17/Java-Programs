package typesOfMethods;

public class methodOverloadingEg1 {
//    public static void main(String[] args) {
//        sum(10,20.7);
//        sum(20.7,10);
//        sum(10,20,30);
//
//    }
    public static void sum(int a,double b){
        double sum=a+b;
        System.out.println("sum of two integers = "+sum);
    }
    public static void sum(double a,int b){
        double sum=a+b;
        System.out.println("sum of two doubles = "+sum);
    }
    public static void sum(int a,int b,int c){
        int sum=a+b+c;
        System.out.println("sum of 3 integers = "+sum);
    }
}

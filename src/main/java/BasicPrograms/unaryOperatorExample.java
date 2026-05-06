package BasicPrograms;

public class unaryOperatorExample {
    public static void main(String[] args) {
        int a = 5, b = 0, c = 0;
        b = ++a; //pre increment a=6,b=6
        System.out.println("Value of a,b,c after b=++a");
        System.out.println("Value of a is " + a);
        System.out.println("Value of b is " + b);
        System.out.println("Value of c is " + c);
        System.out.println("Values of a,b,c after c=a++");
        c=a++; //post increment c=6,a=7
        System.out.println("Value of a is " + a);
        System.out.println("Value of c is " + c);

    }
}

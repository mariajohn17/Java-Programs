package BasicPrograms;

public class unaryDecrementOperator {
    public static void main(String[] args) {
        int a=5,b=0,c=0;
        b=--a; // pre decrement
        System.out.println("Value of a,b,c after b=--a is");
        System.out.println("Value of a is "+a);
        System.out.println("Value of b is "+b);
        System.out.println("Value of b is "+c);
        c=a--; //post decrement
        System.out.println("Value of a,b,c after c=a-- is");
        System.out.println("Value of a is "+a);
        System.out.println("Value of b is "+b);
        System.out.println("Value of c is "+c);

    }
}

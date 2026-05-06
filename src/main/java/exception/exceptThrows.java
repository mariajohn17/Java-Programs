package exception;

import static javax.management.Query.div;

public class exceptThrows {
    public static void main(String[] args) throws InterruptedException,ArithmeticException {
    try{
        div();
    }catch(ArithmeticException e)
    {
        System.out.println(e.getMessage());
        System.out.println("Now caught the exception");
    }
    }
    public static void div() throws InterruptedException,ArithmeticException{
        int a=8,b=0,c=0;
        c=a/b;
        Thread.sleep(2000);
        System.out.println("Hello geeks");
    }
}

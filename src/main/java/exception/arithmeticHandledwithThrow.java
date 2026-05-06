package exception;

public class arithmeticHandledwithThrow {
    public static void main(String[] args) {
        int a=10;
        int b=0;
        if(b==0){
            throw new ArithmeticException("cannot divide by zero");
        }
        int result=a/b;
        System.out.println(result);
    }
}

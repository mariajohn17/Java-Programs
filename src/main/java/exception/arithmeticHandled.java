package exception;

public class arithmeticHandled {
    static int a=5,b=1,result;
    int s=6;

    public static void main(String[] args) {
        try{
            result=a/b;
            System.out.println("div is"+result);

        }
        catch(ArithmeticException e){
            System.out.println(e);
            System.out.println("not possible");
        }
    }
}

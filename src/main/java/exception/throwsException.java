package exception;

public class throwsException {
    public static void checkAge(int age) throws IllegalArgumentException{
        if(age<18){
            throw new ArithmeticException("Access denied-you must be atleast 18 yeras old");
        }
        else{
            System.out.println("Access granted-you are old enough");
        }


    }

    public static void main(String[] args) {
        checkAge(15);
        System.out.println("rest of the statements");
    }
}

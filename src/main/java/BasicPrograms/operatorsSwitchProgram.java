package BasicPrograms;

import java.util.Scanner;

public class operatorsSwitchProgram {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter 2 numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Enter the operator");
        char operator=sc.next().charAt(0); //to read char
        switch(operator){
            case '+':
                System.out.println("sum=" + (a+b));
                break;
            case '-':
                System.out.println("difference=" + (a-b));
                break;
            case '*':
                System.out.println("product=" + (a*b));
                break;
            case '/':
                System.out.println("quotient=" + (a/b));
                break;
            case '%':
                System.out.println("remainder=" + (a%b));
                break;
            default:
                System.out.println("Invalid operator");

        }
    }
}

package BasicPrograms;

import java.util.Scanner;

public class loopingPgm4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any number");
        int num1=sc.nextInt();
        int fact=1;
        for(int n=1;n<=num1;n++){
            fact*=n;

        }
        System.out.println("Factorial of number " +(num1)+" "+"is"+" " +fact);
    }
}

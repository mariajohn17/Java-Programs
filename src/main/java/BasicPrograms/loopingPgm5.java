package BasicPrograms;

import java.util.Scanner;

public class loopingPgm5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any number");
        int num1=sc.nextInt();
        int prod=1;
        System.out.println("Multiplication table is");
        for (int num2=1;num2<=10;num2++ ){
            prod=num2*num1;
        System.out.println((num2)+"*"+(num1)+"="+(prod));
        }
    }
}

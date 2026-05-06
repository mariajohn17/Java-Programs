package BasicPrograms;

import java.util.Scanner;

public class sumOfDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        int number=sc.nextInt();
        int sum=0;
        while(number>0){
            sum+=number%10;
            number=number/10;

        }
        System.out.println("Sum of digits is "+sum);
    }
}

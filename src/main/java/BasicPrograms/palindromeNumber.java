package BasicPrograms;

import java.util.Scanner;

public class palindromeNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        int original=num,rev=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        if(original==rev){
            System.out.println("its palindrome number");
        }
        else{
            System.out.println("its not palindrome number");
        }
    }
}

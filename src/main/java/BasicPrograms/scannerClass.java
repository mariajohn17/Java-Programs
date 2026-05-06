package BasicPrograms;

import java.util.Scanner;

public class scannerClass {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); //scanner class is used to take input from user
        System.out.println("Enter the number");
        int number=sc.nextInt(); //nextInt() is used to take integerinput from user
        if(number>0){
            System.out.println("number is positive");
        }
        else{
            System.out.println("number is negative");
        }

    }
}

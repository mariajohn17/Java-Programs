package BasicPrograms;

import java.util.Scanner;

public class leapYear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any year");
        int Year=sc.nextInt();
        if(Year%4==0){
            System.out.println(Year+" "+"is leap year");
        }
        else{
            System.out.println(Year +"  is not leap year");
        }
    }
}

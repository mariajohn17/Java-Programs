package String;

import java.util.Scanner;

public class vowelsConstantsCounting {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String str=sc.nextLine();
        int vowels=0,consanants=0;
        str=str.toLowerCase();
        for(int i=0;i<str.length();i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else if (ch >= 'a' && ch <= 'z') { //checks with the help of ASCI value

            consanants++;
           }

        }
            System.out.println("Vowels: "+vowels);
            System.out.println("Consanants: "+consanants);

    }
}

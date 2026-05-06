package BasicPrograms;

import java.util.Scanner;

public class alphabetConsanentSwitch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any alphabet");
        char alphabet=sc.next().charAt(0);
        switch (alphabet){
            case 'a':
                System.out.println("Its vowel");
                break;
            case 'A':
                System.out.println("Its vowel");
                break;
            case 'e':
                System.out.println("Its vowel");
                break;
            case 'E':
                System.out.println("Its vowel");
                break;
            case 'i':
                System.out.println("Its vowel");
                break;
            case 'I':
                System.out.println("Its vowel");
                break;
            case 'u':
                System.out.println("Its vowel");
                break;
            case 'U':
                System.out.println("Its vowel");
                break;
            default:
                System.out.println("Its consonant");
        }
    }
}

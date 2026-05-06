package BasicPrograms;

import java.util.Scanner;

public class alphabetVowelConsent {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any alphabet");
        char alphabet=sc.next().charAt(0);
        if(alphabet == 'a' || alphabet == 'e' || alphabet == 'i' || alphabet == 'o' || alphabet == 'u')
        {
            System.out.println("Entered alphabet is a vowel");
        }
        else
        {
            System.out.println("Enter alphabet is a consonant");
        }
    }
}

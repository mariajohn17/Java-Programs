package ArrayPrograms;

import java.util.Scanner;

public class arrayScanner {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size=sc.nextInt();
        int []arr=new int[size]; //single dimensional
        System.out.println("Enter the elements");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt(); //arr[0] arr[1] arr[2]
        }
        System.out.println("The elements are");
        for(int j=0;j<size;j++){
            System.out.print(arr[j]+" ");
        }
    }
}

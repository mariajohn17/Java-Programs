package ArrayPrograms;

import java.util.Scanner;

public class sortArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size=sc.nextInt();
        System.out.println("Enter the elements of array");
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        } //sorting
        System.out.println("sorted array is");
        for(int i=0;i<size;i++){
            for(int j=i+1;j<size;j++) {
                int tmp = 0;
                if (arr[i] > arr[j]) {
                    tmp = arr[i];
                    arr[i] = arr[j]; //swap element of arr[i] with arr[j]
                    arr[j] = tmp;
                }
            }
                System.out.print(" "+arr[i]);
            }


        }

    }


package ArrayPrograms;

import java.util.Scanner;

public class multiDimensionalArrayScanner {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows");
        int row=sc.nextInt();
        System.out.println("Enter number of columns");
        int column=sc.nextInt();
        int[][] arr=new int[row][column]; //multi dimensional
        System.out.println("Enter the elements of multi dimensional array");
        //read elements from user
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                arr[i][j]=sc.nextInt(); //read elements
            }
        }
        //print array elements
        System.out.println("Array elements are");
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                System.out.print(" "+arr[i][j]); //print array
            }
            System.out.println();
        }


    }
}

package ArrayPrograms;

import java.util.Scanner;

public class multiDimensionalArrayAddition {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows of array1");
        int row1=sc.nextInt();
        System.out.println("Enter the number of column of array1");
        int column1=sc.nextInt();
        int[][] array1=new int[row1][column1];
        System.out.println("Enter the elements of array1");
        for(int i=0;i<row1;i++) {
            for (int j = 0; j < column1; j++) {
                array1[i][j] = sc.nextInt(); //read elements of array 1
            }
        }
            System.out.println("Enter the number of rows of array2");
            int row2=sc.nextInt();
            System.out.println("Enter the number of column of array2");
            int column2=sc.nextInt();
            int[][] array2=new int[row2][column2];
        System.out.println("Enter the elements of array2");
            for(int i=0;i<row2;i++) {
                for (int j = 0; j < column2; j++) {
                    array2[i][j] = sc.nextInt(); //read elements of array 1
                }
            }
                //to print array1
                System.out.println("Array elements of array1");
                for (int i = 0; i < row1; i++) {
                    for (int j = 0; j < column1; j++) {
                        System.out.print(" " + array1[i][j]); //print array
                    }
                    System.out.println();
                }
                    //to print array 2
                    System.out.println("Array elements of array2");
                    for (int i = 0; i < row2; i++) {
                        for (int j = 0; j < column2; j++) {
                            System.out.print(" " + array2[i][j]); //print array
                        }
                        System.out.println();
                    }

            int[][] sumarray=new int[row1][column1];
                    for(int i=0;i<row1;i++){
                        for(int j=0;j<column1;j++){
                            sumarray[i][j]=array1[i][j]+array2[i][j];

                        }
                    }
            //print sum array
        System.out.println("Array elements after addition");
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < column1; j++) {
                System.out.print(" " + sumarray[i][j]); //print array
            }
            System.out.println();
        }


                }
            }
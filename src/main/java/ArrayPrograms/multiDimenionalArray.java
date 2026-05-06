package ArrayPrograms;

public class multiDimenionalArray {
    public static void main(String[] args) {
        //declaration and initialzing 3D arrayor multi dimensional
        int[][] array = {{1, 2, 3}, {1, 2, 4}, {1, 2, 5}};
        //int [][] arrname=new int[3][3];declaration and instantiation
        //printing 3D array
        for (int i = 0; i < 3; i++)//for row size=3)
        {
            for (int j = 0; j < 3; j++) { //for column size=3
                System.out.print(array[i][j] + " ");

            }
            System.out.println();    //array[0][0]=1 array[0][1]=2 array[0][2]=3

        }
    }
}

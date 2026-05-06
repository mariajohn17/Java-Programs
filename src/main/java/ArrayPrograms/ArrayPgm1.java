package ArrayPrograms;

public class ArrayPgm1 {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};//array declaration and initialization
        System.out.println("The elements of array are");
        for(int i=0;i<arr.length;i++){ //arr.length-gives the size of array,here arr.length=5
            System.out.println(arr[i]+" ");
        }
        int[] arr2=new int[5]; //array declaration and then memory allaocation-dynamic initialization
        arr[0]=100;
        arr[1]=200;
        arr[2]=300;
        arr[3]=400;
        arr[4]=500;
        System.out.println("\n the elements of second arraya are");
    }
}

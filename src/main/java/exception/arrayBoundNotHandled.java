package exception;

public class arrayBoundNotHandled {
    public static void main(String[] args) {
        int[] arr=new int[5];
        for(int i=0;i<=5;i++){
            arr[i]=i; //array exception as arr[5] means out of bond
            System.out.println(arr[i]);
        }
        System.out.println("Array exception Examples");
    }
}

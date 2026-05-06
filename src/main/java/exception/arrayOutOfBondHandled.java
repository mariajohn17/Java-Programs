package exception;

public class arrayOutOfBondHandled {
    public static void main(String[] args) {
        int[] arr=new int[5];
        try{
            for(int i=0;i<=5;i++){
                arr[i]=i;
                System.out.println(arr[i]);
            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e);
            System.out.println("test execution");
        }
        finally { //optional
            System.out.println("good bye");
            System.out.println("test execution");
        }
    }
}

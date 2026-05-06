package BasicPrograms;

public class loopingPgm3 {
    public static void main(String[] args) {
        int num1=20,sum=0;
        do {
            if(num1%2==0){
                sum+=num1;
                System.out.println(num1);

            }
            num1++;

        }while(num1<=50);
        System.out.println("Sum of even number between 20 to 50 is "+ sum);
    }
}

package BasicPrograms;

public class loopingPgm1 {
    public static void main(String[] args) {
        int num=100;
        while(num>=50){
            System.out.println(num);
            num--;
        }
        System.out.println("do while");
        int num1=100;
        do{
            System.out.println(num1);
            num1--;
        }while(num1>=50);
    }
}

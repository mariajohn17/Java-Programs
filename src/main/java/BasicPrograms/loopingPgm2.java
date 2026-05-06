package BasicPrograms;

public class loopingPgm2 {
    public static void main(String[] args) {
        int num=1,sum=0;
        while(num<=10){
            System.out.println(num);
            sum+=num;
            num++;
        }
        System.out.println("sum=" +sum);
    }
}

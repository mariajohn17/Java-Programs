package BasicPrograms;

public class loopingProgram {
    public static void main(String[] args) {
        //while loop initialization,condition,increment/decrement
        int j=1;//initialization
        while(j<=5){ //entry controlled loop
            System.out.println(j);
            j++;
        }
        //do while loop -exit controlled loop
        int k=1;
        do{
            System.out.println(k);
            k++;
        }while(k<=5);
        //for loop
        for(int i=0;i<=5;i++){
            System.out.println(i);
        }
    }
}

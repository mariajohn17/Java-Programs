package BasicPrograms;

public class totalAvg {
    public static void main(String[] args) {
        int subject1=90,subject2=80,subject3=80,subject4=70,subject5=60,sum;
        float avg,percent;

        sum=subject1+subject2+subject3+subject4+subject5;
        avg=(sum/5);
        percent=(avg/100)*100;

        System.out.println("Total of five subject is "+sum);
        System.out.println("Average of five subject is "+avg);
        System.out.println("Percentage of five subject is "+percent);

    }
}

package ArrayPrograms;

public class forEachPgmArray { //advanced for loop or enhanced for loop
    public static void main(String[] args) {
        char[] vowels={'a','e','i','o','u'};
        //iterating through an array using for each loop
        for(char vow:vowels){ //given char as array is char type and vow is just a variable to store array elements
            System.out.print(vow);


        }
        //using an integer data type..find the sum of array elements
        int[] numbers={1,2,3,4,5,6};
        int sum=0;
        for(int num:numbers){
            sum=sum+num;
        }
        System.out.println("\nsum of array elements "+sum);
    }
}

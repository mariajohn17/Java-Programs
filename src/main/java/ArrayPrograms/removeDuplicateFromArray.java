package ArrayPrograms;

import java.util.Scanner;

public class removeDuplicateFromArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[5];
        System.out.println("Enter elements of array");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println("Array without duplicates"); //2 2 3 3 4
        for(int i=0;i<5;i++){              //1st exec: i=0,j=0 but j<i is false so i increment then if(!duplicate)so print 2
                                           //2nd exec : i=1,j=0 j<i 0<1 so if arr[1]==arr[0] i.e 2==2 yes so break
                                                    //j=1, so 1<1 so false so increment i
                                          //3rd exec : i=2,j=0 , 0<2 so if arr[2]==arr[0] i.e 3==2 no so if(!duplicate
                                         //4th exec : i=3,j=0 , arr[3]==arr[0] i.e 3==2 ,false then j increment
                                                          //j=1 arr[3]==arr[1] i.e 3==2 false then j increment
                                                          //j=2 arr[3]==arr[2] i.e 3==3 true duplicate =true break if(!duplicate) then print 3
                                          //5th exec : i=4,j=0 ,arr[4]==arr[0] i.e 4==2 false
                                                      //i=4,j=1 , arr[4]==arr[1] i.e 4==2 false
                                                      //i=4,j=2, arr[4]==arr[2] i.e 4==3 false
                                                     //i=4,j=3, arr[4]==arr[3] i.e 4==3 false
                                                     //i=4,j=4, arr[4]==arr[4] i.e 4==4  true so break then if(!duplicate) i.e if(false) so print 4
            boolean duplicate=false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    duplicate=true;
                    break;
                }
            }
            if(!duplicate){
                System.out.println(arr[i] + " ");
            }
        }
    }
}

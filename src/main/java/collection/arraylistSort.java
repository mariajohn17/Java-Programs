package collection;

import java.util.ArrayList;
import java.util.Collections;

public class arraylistSort {
    public static void main(String[] args) {
        ArrayList<String> arraylist=new ArrayList<>();
        arraylist.add("India");
        arraylist.add("China");
        arraylist.add("US");
        arraylist.add("america"); //if its 'america' its not sorted properly why?

        System.out.println("array list beefore sorting");
        System.out.println(arraylist); //arraylist is printed then why we are using for loop?
        //to sort use sort method
        //Collections.sort(arraylist);
        Collections.sort(arraylist,String.CASE_INSENSITIVE_ORDER);

        System.out.println("arraylist after sorting");
        System.out.println(arraylist);


    }
}

package collection;

import java.util.ArrayList;
import java.util.Collections;

public class convertArrayToArrayList {
    public static void main(String[] args) {
        String array[]={"Hi","Hello","Bye"};
        ArrayList<String> arraylist=new ArrayList<>();
        Collections.addAll(arraylist,array);
        arraylist.add("string1");
        arraylist.add("string2");
        System.out.println("arraylist after converting array");
        for(String str:arraylist){
            System.out.println(str);
        }
        //System.out.println(arraylist);

    }
}

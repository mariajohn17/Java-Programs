package collection;

import java.util.ArrayList;
import java.util.List;

public class listString {
    public static void main(String[] args) {
        //create string list
        List<String> li=new ArrayList<>();
        li.add("java");
        li.add("is");
        li.add("a");
        li.add("powerful");
        li.add("language");

        for(String str:li){
            System.out.print(str+" ");
        }
        System.out.println();
        System.out.println("______");
        li.add(2,"are"); //inserts 8 in indeex 2 other element
        System.out.println();
        for(String str:li){
            System.out.print(str+" ");
        }
        System.out.println();
        li.remove(4); //removes from specified index
        System.out.println("after removing from index position through 'remove'");
        for(String str:li){
            System.out.print(str+" ");
        }
        System.out.println();
        System.out.println("___");
        li.set(2,"good"); //replace element at 2nd posiiton
        System.out.println("output after inserting element through 'set'");
        for(String str:li){
            System.out.print(str+" ");
        }
        System.out.println();
        System.out.println("______");
        System.out.println("index position of element 'java' is "+li.indexOf("java"));
        System.out.println("____");
        System.out.println("value of index position 3 is "+li.get(3));
        System.out.println("____");
        System.out.println("checks if element is present in list "+li.contains("java"));
        System.out.println("____");
        System.out.println("size of list is "+li.size());
        System.out.println("after clearing list");
        li.clear();
        for(String str:li){
            System.out.println(str+"");
        }
    }
}


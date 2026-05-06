package collection;

import java.util.ArrayList;
import java.util.List;

public class listEg {
    public static void main(String[] args) {
        //create integer list
        List<Integer> li=new ArrayList<>();
        li.add(1);
        li.add(2);
        li.add(3);
        li.add(4);

        for(int num:li){
            System.out.println(num+"");
        }
        System.out.println("______");
        li.add(2,8); //inserts 8 in indeex 2 other element
        System.out.println();
        for(int num:li){
            System.out.println(num+"");
        }
        li.remove(4); //removes from specified index
        System.out.println("after removing from index position through 'remove'");
        for(int num:li){
            System.out.println(num+"");
        }
        System.out.println("___");
        li.set(2,6); //replace element at 2nd posiiton
        System.out.println("output after inserting element through 'set'");
        for(int num:li){
            System.out.println(num+"");
        }
        System.out.println("______");
        System.out.println("index position of element 2 is "+li.indexOf(2));
        System.out.println("____");
        System.out.println("value of index position 3 is "+li.get(3));
        System.out.println("____");
        System.out.println("checks if element is present in list "+li.contains(6));
        System.out.println("____");
        System.out.println("size of list is "+li.size());
        System.out.println("after clearing list");
        li.clear();
        for(int num:li){
            System.out.println(num+"");
        }
    }
}

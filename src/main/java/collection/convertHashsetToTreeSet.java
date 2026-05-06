package collection;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class convertHashsetToTreeSet { //to sort elements and enable ordered operations
    public static void main(String[] args) {
        HashSet<String> hs=new HashSet<>();
        hs.add("element1");
        hs.add("element2");
        hs.add("element3");
//display hashset elements
        System.out.println(hs);
//creating treeset of hashset elements
        Set<String> tset=new TreeSet<String>(hs);
System.out.println(tset);
}
}
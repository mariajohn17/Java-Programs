package collection;

import java.util.Iterator;
import java.util.TreeSet;

public class treeSet {
    public static void main(String[] args) {
        TreeSet<String> ts=new TreeSet<>();
        ts.add("maria");
        ts.add("anna");
        ts.add("kavu");
        ts.add("rishi");
        ts.add("rishi");
        Iterator<String> str = ts.iterator();
        while (str.hasNext()) { //checks if there is any value next?returns true if and only if this scanner has another token(value/data)
            System.out.println(str.next()); //next item //finds and returns the  next complete token(value/data)
        }
    }
}

package collection;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class linkedHashSet {
    public static void main(String[] args) {
        LinkedHashSet<String> lhs=new LinkedHashSet<>(); //ordered hashset
        lhs.add("maria");
        lhs.add("anna");
        lhs.add("kavu");
        lhs.add("rishi");
        lhs.add("rishi");
        Iterator<String> str = lhs.iterator();
        while (str.hasNext()) { //checks if there is any value next?returns true if and only if this scanner has another token(value/data)
            System.out.println(str.next()); //next item //finds and returns the  next complete token(value/data)
        }
    }
}

package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class setExample {
    public static void main(String[] args) {


        Set<String> sample = new HashSet<>();
        sample.add("maria");
        sample.add("john");
        sample.add("anna");
        sample.add("celin");
        sample.add("maria"); //duplicate element will not get inserted
        Iterator<String> itr = sample.iterator();
        while (itr.hasNext()) { //checks if there is any value next?returns true if and only if this scanner has another token(value/data)
            System.out.println(itr.next()); //next item //finds and returns the  next complete token(value/data)
        }
    }
}

package collection;

import java.util.HashSet;
import java.util.Iterator;

public class hashSet {
    public static void main(String[] args) {
        HashSet<Integer> hs=new HashSet<>();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(40);
        hs.add(40);
        Iterator<Integer> itr = hs.iterator();
        while (itr.hasNext()) { //checks if there is any value next?returns true if and only if this scanner has another token(value/data)
            System.out.println(itr.next()); //next item //finds and returns the  next complete token(value/data)
        }

    }
}

package collection;

import java.util.ArrayList;
import java.util.Collection;

public class basicCollections {
    public static void main(String[] args) {
        Collection col=new ArrayList();//interfacename referancename=new implementing classname
        //Collection col=new ArrayList
        col.add(8);
        col.add("Java");
        col.add('c');
        col.add(12.5);
        col.add(true);
        System.out.println(col);
        System.out.println("_____________");
        Collection<Integer> coll=new ArrayList<>();
        coll.add(4);
        coll.add(5);
        coll.add(7);
        coll.add(8);
        for(int con:coll){
            System.out.println(con);
        }
        System.out.println("________");
        Collection<String> cols=new ArrayList<>();
        cols.add("maria");
        cols.add("john");
        for(String conn:cols){
            System.out.println(conn);
        }
    }
}

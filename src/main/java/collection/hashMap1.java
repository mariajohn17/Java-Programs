package collection;

import java.util.HashMap;

public class hashMap1 {
    public static void main(String[] args) {
        HashMap<Integer,String> languages=new HashMap<>();
        languages.put(1,"java");
        languages.put(2,"python");
        languages.put(3,"javascript");
        System.out.println("HashMap "+languages);
        System.out.println(languages.get(3));
        boolean value=languages.remove(2,"python");
        System.out.println("removed value "+value);
        System.out.println("languages "+languages);

    }
}

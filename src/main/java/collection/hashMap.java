package collection;

import java.util.HashMap;

public class hashMap {
    public static void main(String[] args) {
        HashMap<String,Integer> hsm=new HashMap<>();
        hsm.put("maria",20);
        hsm.put("celin",23);
        hsm.put("john",34);
        hsm.put("celin",12); //duplicate not allowed,unordered
        for(String k:hsm.keySet()){
            System.out.println(("key: "+k+"&"+"value: "+hsm.get(k)));
            //System.out.println(hsm);
        }
    }
}

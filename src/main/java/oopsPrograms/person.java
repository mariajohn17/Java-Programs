package oopsPrograms;

import com.sun.security.jgss.GSSUtil;

public class person {
    int age;
    String name;
person (String name,int age){
    this.age=age;
    this.name=name;

    }

    public static void main(String[] args) {
        person p1=new person("maria",32);
        person p2=new person("anna",2);
        System.out.println(p1.name +" "+ p1.age);
        System.out.println(p2.name + " " +p2.age);
    }
}

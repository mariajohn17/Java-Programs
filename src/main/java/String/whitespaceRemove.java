package String;

public class whitespaceRemove {
    public static void main(String[] args) {
        String str="Hello World";
       // System.out.println("after space removal "+ str.replaceAll("\\s",""));
        System.out.println("after space removal "+str.replace(" ",""));
        System.out.println(str.replace('l','L'));
        String str1="a.b.c";
        System.out.println("output after replace");
        System.out.println(str1.replace(".","-"));
        System.out.println("output after replaceall");
        System.out.println(str1.replaceAll(".","-"));
    }
}

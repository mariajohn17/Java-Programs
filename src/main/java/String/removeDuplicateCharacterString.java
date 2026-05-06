package String;

public class removeDuplicateCharacterString {
//    public static void main(String[] args) {
//        String str="programming";
//        String result="";
//        for(int i=0;i<str.length();i++){
//            if (str.charAt(i).equals str.charAt(i+1))
//            {
//
//            }
//        }
//    }
public static void main(String[] args) {
    String str="programming";
    StringBuilder result=new StringBuilder();
    for(int i=0;i<str.length();i++){
        char c=str.charAt(i);
        if(result.indexOf(String.valueOf(c))==-1)
        {
            result.append(c);
        }
    }
    System.out.println(result);
}
}

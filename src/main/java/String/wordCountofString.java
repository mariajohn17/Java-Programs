package String;

public class wordCountofString {
    public static void main(String[] args) {
        String str=" Java is a high level programming language";
       String[] words=str.trim().split("\\s+");
        //String[] words=str.trim().split("m");//\\s" white space "+" one more space..split word when white space is encountered and stored in array
        System.out.println("word count : "+words.length);//array(words).length
        for(String strr:words){ //to print splitted words
            System.out.println(strr);
        }
    }
    // The split() method divides  a string into parts(called tokens) based on a delimiter
    //iN this case,we use "\\s+" as the delimiter, which matches one or more whitespace characters (spaces,tabs etc)
    //the trim() method is used  to remove any leading or trailing whitespace from the original string before
}

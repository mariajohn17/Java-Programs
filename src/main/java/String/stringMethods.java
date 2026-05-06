package String;

public class stringMethods {
    public static void main(String[] args) {
        String str1="Hello World!";
        int length= str1.length(); //to find length off string
        System.out.println("Size of string is "+length);
        char ch=str1.charAt(0); //returns character at specified index charAt(int index)
        char ch1=str1.charAt(4);
        System.out.println("The character at 0th position is "+ch);
        System.out.println("The character at 4th position is "+ch1);
        String substr= str1.substring(0,6); //extracts a portion of string..endindex is not included
        System.out.println("Substring of string is "+substr);
        String substr1=str1.substring(0,7);
        System.out.println("Substring is "+substr1);
        String str3="hELLO wORLD!";
        if(str1.equals(str3)){    /// compares 2 strings for equality
            System.out.println("equal");
        }
        else {
            System.out.println("not equal");
        }
        if(str1.equalsIgnoreCase(str3)){ //ignore case
            System.out.println("equal");
        }
        else {
            System.out.println("not equal");
        }
        //toUpperCase and toLowerCase -changes case
        String str4="minu";
        String upperstr4=str4.toUpperCase();
        System.out.println("string converted to uppercase is "+upperstr4);
        String str5="MARIA";
        String lowerstr5=str5.toLowerCase();
        System.out.println("string converted to lowercase is "+lowerstr5);
        //trim-to remove whitespaces at both the ends
        String str6=" Good Morning Maria ";
        System.out.println(str6);
        String trimmedstr6=str6.trim();
        System.out.println("string after removing whitespace\n"+trimmedstr6);

        //string concatination
        String result="Hello"+" "+" World";
        System.out.println("result of concatination with +operator " +result);
        String result1="Hello".concat("World");
        System.out.println("result of concatination with concat method "+result1);
        String result2=str6.concat(str1);
        System.out.println(result2);
    }
}

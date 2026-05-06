package constructor;

public class parameterisedConstructor {
    int x;
    public parameterisedConstructor(int y) //constructor
    {
        x=y;
    }

    public static void main(String[] args) {
        parameterisedConstructor myObj=new parameterisedConstructor(5);
        System.out.println(myObj.x);

    }
}

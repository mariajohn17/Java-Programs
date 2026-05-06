package BasicPrograms;

public class abstractMethodDefinition extends abstractMethod{ //using extends keyword we are calling abstract class in which abstract method is defined
    public void display(){
        System.out.println("This is the implementation of abstract method");
    }

    public static void main(String[] args) {
        abstractMethodDefinition obj=new abstractMethodDefinition();
        obj.display();
    }
}

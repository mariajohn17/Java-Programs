package abstraction;

public class testAbstraction {
    public static void main(String[] args) {
        shape s=new circle(); //classname referencename=new implementing class name
        shape r=new rectangle();
       s.draw();
       r.draw();

    }
}

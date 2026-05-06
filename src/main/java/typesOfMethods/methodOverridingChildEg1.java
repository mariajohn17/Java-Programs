package typesOfMethods;

public class methodOverridingChildEg1 extends methodOverridingParentEg1{
    public void show(){
        a=a+1;
        System.out.println("This is child class method");
        System.out.println(a);
    }
    public void display(){
        System.out.println("This is child class new method");
    }
}

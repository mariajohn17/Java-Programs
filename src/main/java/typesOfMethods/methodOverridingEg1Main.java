package typesOfMethods;

public class methodOverridingEg1Main {
    public static void main(String[] args) {
        methodOverridingParentEg1 p=new methodOverridingParentEg1();
        p.show();
        methodOverridingChildEg1 c=new methodOverridingChildEg1();
        c.show();
        c.display(); //not to show method overrriding
        methodOverridingParentEg1 p1=new methodOverridingChildEg1(); //parent class reference and child class object
        p1.show(); //this method is overridden so it will  call child class method because of overrriding
        p1.show1();//this method is not overriden it will call parent class method

    }
}

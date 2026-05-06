package inheritancepkg;

public class rectangle extends shape{

    public void draw(){
        System.out.println("painting");
    }
    public void area(){
        a=10;
        b=2;
        int area=a*b;
        System.out.println("Area is"+area);
    }
    public void colour(){
        System.out.println("colouring");
    }
}

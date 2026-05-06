package typesOfMethods;

public class methodOverloadingEg2 {
    static double area=0.0;
    public static void area(double r)
    {
        area=3.14*r*r;
        System.out.println("Area of circle is = "+area);
    }
    public static void area(int side){
        area=side*side;
        System.out.println("Area of square is = "+area);
    }
    public static void area(double base,double height){
        area=0.5*(base*height);
        System.out.println("Area of triangle is = "+area);
    }
}

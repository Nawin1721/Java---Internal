abstract class Shape{
    abstract void area();
}
class Circle extends Shape{
    double r =5;
    void area(){
        System.out.println("The area of Circle is : " + (3.14)*(r*r));
    }
} 
class Rectangle extends Shape{
    int l = 10 ;
    int b = 5;
    void area(){
        System.out.println("The area of Rectangle is : " + (l*b));
    }
}
class Traingle extends Shape{
    int b = 6;
    int h = 4;
    void area(){
        System.out.println("The Area of Traingle is : " + (0.5*b*h));
    }
}

public class AbstractClass{
    public static void main(String[] args){
        Shape s;
        s = new Circle();
        s.area();
        s = new Rectangle();
        s.area();
        s = new Traingle();
        s.area();
    }
}
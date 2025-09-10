public class Problem6 {
    static abstract class Shape { abstract double area(); }
    static class Rectangle extends Shape {
        double length, breadth;
        Rectangle(double l, double b){length=l; breadth=b;}
        double area(){ return length*breadth; }
    }
    static class Circle extends Shape {
        double radius;
        Circle(double r){radius=r;}
        double area(){ return Math.PI*radius*radius; }
    }
    public static void main(String[] args) {
        Rectangle r = new Rectangle(5,10);
        Circle c = new Circle(7);
        System.out.printf("Rectangle Area = %.0f%n", r.area());
        System.out.printf("Circle Area = %.2f%n", c.area());
    }
}

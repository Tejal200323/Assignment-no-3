public class Problem27 {
    interface Shape { double calculateArea(); }
    static class Circle implements Shape { double radius; Circle(double r){radius=r;} public double calculateArea(){ return Math.PI*radius*radius; } }
    static class Rectangle implements Shape { double length,breadth; Rectangle(double l,double b){length=l;breadth=b;} public double calculateArea(){ return length*breadth; } }
    static class Square implements Shape { double side; Square(double s){side=s;} public double calculateArea(){ return side*side; } }
    public static void main(String[] args) {
        System.out.printf("Circle Area = %.1f%n", new Circle(5).calculateArea());
        System.out.println("Rectangle Area = " + (int)new Rectangle(10,5).calculateArea());
        System.out.println("Square Area = " + (int)new Square(4).calculateArea());
    }
}

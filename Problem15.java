public class Problem15 {
    static class ShapeArea {
        int calculateArea(int side){ return side*side; }
        int calculateArea(int length,int breadth){ return length*breadth; }
        double calculateArea(double radius){ return Math.PI*radius*radius; }
    }
    public static void main(String[] args) {
        ShapeArea s = new ShapeArea();
        System.out.println("Square Area = " + s.calculateArea(5));
        System.out.println("Rectangle Area = " + s.calculateArea(4,6));
        System.out.printf("Circle Area = %.2f%n", s.calculateArea(3.0));
    }
}

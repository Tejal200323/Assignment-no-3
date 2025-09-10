public class Problem13 {
    static abstract class Shape { abstract void draw(); }
    static class Circle extends Shape { int radius; Circle(int r){radius=r;} void draw(){ System.out.println("Drawing Circle of radius " + radius); } }
    static class Rectangle extends Shape { int length,breadth; Rectangle(int l,int b){length=l;breadth=b;} void draw(){ System.out.println("Drawing Rectangle of length " + length + " and breadth " + breadth); } }
    public static void main(String[] args) {
        new Circle(7).draw();
        new Rectangle(5,10).draw();
    }
}

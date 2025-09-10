public class Problem17 {
    static class Vehicle { void displaySpeed(){ System.out.println("Vehicle speed unknown"); } }
    static class Car extends Vehicle { void displaySpeed(){ System.out.println("Car speed 120 km/h"); } }
    static class Bike extends Vehicle { void displaySpeed(){ System.out.println("Bike speed 80 km/h"); } }
    public static void main(String[] args) {
        new Car().displaySpeed();
        new Bike().displaySpeed();
    }
}

public class Problem8 {
    static class Vehicle { String brand; int speed; Vehicle(String b,int s){brand=b;speed=s;} }
    static class Car extends Vehicle { String modelType; Car(String b,int s,String m){super(b,s);modelType=m;} }
    static class Bike extends Vehicle { String modelType; Bike(String b,int s,String m){super(b,s);modelType=m;} }
    public static void main(String[] args) {
        Car car = new Car("Honda",180,"Civic");
        Bike bike = new Bike("Yamaha",120,"R15");
        System.out.println("Car -> " + car.brand + " " + car.modelType + ", Speed=" + car.speed);
        System.out.println("Bike -> " + bike.brand + " " + bike.modelType + ", Speed=" + bike.speed);
    }
}

public class Problem22 {
    interface LandVehicle { void driveOnLand(); }
    interface WaterVehicle { void driveOnWater(); }
    static class AmphibiousVehicle implements LandVehicle, WaterVehicle {
        String name;
        AmphibiousVehicle(String n){name=n;}
        public void driveOnLand(){ System.out.println(name + " -> Driving on Land"); }
        public void driveOnWater(){ System.out.println(name + " -> Driving on Water"); }
    }
    public static void main(String[] args) {
        AmphibiousVehicle a = new AmphibiousVehicle("HydroCar");
        a.driveOnLand();
        a.driveOnWater();
    }
}

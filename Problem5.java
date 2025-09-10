public class Problem5 {
    private static class TemperatureSensor {
        private int temperature;
        public void setTemperature(int t) {
            if (t >= 0 && t <= 100) temperature = t;
            else System.out.println("Temperature out of range");
        }
        public int getTemperature() { return temperature; }
    }
    public static void main(String[] args) {
        TemperatureSensor s = new TemperatureSensor();
        s.setTemperature(-5);
    }
}

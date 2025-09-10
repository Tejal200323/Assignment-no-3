public class Problem3 {
    private static class Employee {
        private int age;
        public void setAge(int age) {
            if (age >= 18) this.age = age;
            else System.out.println("Invalid age");
        }
        public int getAge() { return age; }
    }
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setAge(17);
        System.out.println(e.getAge() == 0 ? "" : "Age = " + e.getAge());
    }
}

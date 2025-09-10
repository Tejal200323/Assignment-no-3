public class Problem14 {
    static abstract class Employee { String name; double salary; Employee(String n,double s){name=n;salary=s;} abstract double calculateBonus(); }
    static class Manager extends Employee { Manager(String n,double s){super(n,s);} double calculateBonus(){ return salary*0.20; } }
    static class Developer extends Employee { Developer(String n,double s){super(n,s);} double calculateBonus(){ return salary*0.10; } }
    public static void main(String[] args) {
        Manager m = new Manager("Anita",50000);
        Developer d = new Developer("Rohit",40000);
        System.out.println(m.name + " Bonus = " + (int)m.calculateBonus());
        System.out.println(d.name + " Bonus = " + (int)d.calculateBonus());
    }
}

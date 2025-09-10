public class Problem16 {
    static class Employee { String name; double salary; Employee(String n,double s){name=n;salary=s;} void displaySalary(){ System.out.println(name + " Total Salary = " + (int)salary); } }
    static class Manager extends Employee { Manager(String n,double s){super(n,s);} void displaySalary(){ System.out.println(name + " Total Salary = " + (int)(salary*1.20)); } }
    static class Developer extends Employee { Developer(String n,double s){super(n,s);} void displaySalary(){ System.out.println(name + " Total Salary = " + (int)(salary*1.10)); } }
    public static void main(String[] args) {
        new Manager("Anita",50000).displaySalary();
        new Developer("Rohit",40000).displaySalary();
    }
}

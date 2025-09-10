public class Problem29 {
    static abstract class Employee { String name; int id; Employee(String n,int i){name=n;id=i;} abstract double calculateSalary(); }
    interface BonusEligible { double calculateBonus(); }
    static class PermanentEmployee extends Employee implements BonusEligible {
        double basicSalary, hra;
        PermanentEmployee(String n,int i,double b,double h){super(n,i);basicSalary=b;hra=h;}
        double calculateSalary(){ return basicSalary + hra; }
        public double calculateBonus(){ return calculateSalary() * 0.10; }
    }
    static class ContractEmployee extends Employee {
        double hourlyRate; int hoursWorked;
        ContractEmployee(String n,int i,double r,int h){super(n,i);hourlyRate=r;hoursWorked=h;}
        double calculateSalary(){ return hourlyRate * hoursWorked; }
    }
    public static void main(String[] args) {
        PermanentEmployee p1 = new PermanentEmployee("Amit",1,50000,5000);
        PermanentEmployee p2 = new PermanentEmployee("Sunita",2,40000,4000);
        ContractEmployee c1 = new ContractEmployee("Neha",3,300,100);
        ContractEmployee c2 = new ContractEmployee("Karan",4,250,120);
        System.out.println(p1.name + " Salary = " + (int)p1.calculateSalary() + ", Bonus = " + (int)p1.calculateBonus());
        System.out.println(p2.name + " Salary = " + (int)p2.calculateSalary() + ", Bonus = " + (int)p2.calculateBonus());
        System.out.println(c1.name + " Salary = " + (int)c1.calculateSalary());
        System.out.println(c2.name + " Salary = " + (int)c2.calculateSalary());
    }
}

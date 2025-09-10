public class Problem7 {
    static class Employee {
        String name; double basicSalary;
        Employee(String n,double s){name=n; basicSalary=s;}
    }
    static class RegularEmployee extends Employee {
        RegularEmployee(String n,double s){super(n,s);}
        double netSalary(){ return basicSalary * 1.10; }
    }
    static class ContractEmployee extends Employee {
        ContractEmployee(String n,double s){super(n,s);}
        double netSalary(){ return basicSalary * 1.05; }
    }
    public static void main(String[] args) {
        RegularEmployee r = new RegularEmployee("Rahul",20000);
        ContractEmployee c = new ContractEmployee("Riya",15000);
        System.out.println("Rahul Net Salary = " + (int)r.netSalary());
        System.out.println("Riya Net Salary = " + (int)c.netSalary());
    }
}

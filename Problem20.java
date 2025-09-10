public class Problem20 {
    static class Employee { String name; double salary; Employee(String n,double s){name=n;salary=s;} void displaySalary(){ System.out.println(name + " Salary=" + (int)salary); } }
    static class TeachingStaff extends Employee { String subject; TeachingStaff(String n,double s,String sub){super(n,s);subject=sub;} void displaySalary(){ System.out.println(name + " -> Subject=" + subject + ", Salary=" + (int)salary); } }
    static class Professor extends TeachingStaff { String specialization; Professor(String n,double s,String sub,String spec){super(n,s,sub);specialization=spec;} void displaySalary(){ System.out.println(name + " -> Subject=" + subject + ", Specialization=" + specialization + ", Salary=" + (int)salary); } }
    static class Lecturer extends TeachingStaff { String department; Lecturer(String n,double s,String sub,String dept){super(n,s,sub);department=dept;} void displaySalary(){ System.out.println(name + " -> Subject=" + subject + ", Department=" + department + ", Salary=" + (int)salary); } }
    public static void main(String[] args) {
        Professor p = new Professor("Dr. Sharma",80000,"Math","Algebra");
        Lecturer l = new Lecturer("Ms. Mehta",50000,"Physics","Science");
        p.displaySalary();
        l.displaySalary();
    }
}

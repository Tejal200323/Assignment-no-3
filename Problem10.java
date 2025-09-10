public class Problem10 {
    static class Staff { String name; double salary; Staff(String n,double s){name=n;salary=s;} }
    static class TeachingStaff extends Staff { String subject; TeachingStaff(String n,double s,String sub){super(n,s);subject=sub;} }
    static class NonTeachingStaff extends Staff { String department; NonTeachingStaff(String n,double s,String dep){super(n,s);department=dep;} }
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff("Anita",50000,"Math");
        NonTeachingStaff nt = new NonTeachingStaff("Ramesh",40000,"Admin");
        System.out.println(t.name + " -> " + t.subject + ", " + (int)t.salary);
        System.out.println(nt.name + " -> " + nt.department + ", " + (int)nt.salary);
    }
}

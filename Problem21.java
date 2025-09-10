public class Problem21 {
    static class Staff { String name; int staffId; Staff(String n,int id){name=n;staffId=id;} void displayDetails(){ System.out.println(name + " -> Staff ID=" + staffId); } }
    static class Doctor extends Staff { String specialization; Doctor(String n,int id,String spec){super(n,id);specialization=spec;} void displayDetails(){ System.out.println(name + " -> Staff ID=" + staffId + ", Specialization=" + specialization); } }
    static class Nurse extends Staff { String shift; Nurse(String n,int id,String shift){super(n,id);this.shift=shift;} void displayDetails(){ System.out.println(name + " -> Staff ID=" + staffId + ", Shift=" + shift); } }
    public static void main(String[] args) {
        new Doctor("Dr. Reddy",101,"Cardiology").displayDetails();
        new Nurse("Nisha",102,"Night").displayDetails();
    }
}

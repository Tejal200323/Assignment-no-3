public class Problem23 {
    static class Member { String name; int id; Member(String n,int i){name=n;id=i;} void displayInfo(){ System.out.println(name + " -> ID=" + id); } }
    static class Teacher extends Member { String subject; Teacher(String n,int i,String s){super(n,i);subject=s;} void displayInfo(){ System.out.println(name + " -> ID=" + id + ", Subject=" + subject); } }
    static class Student extends Member { int grade; Student(String n,int i,int g){super(n,i);grade=g;} void displayInfo(){ System.out.println(name + " -> ID=" + id + ", Grade=" + grade); } }
    static class Staff extends Member { String department; Staff(String n,int i,String d){super(n,i);department=d;} void displayInfo(){ System.out.println(name + " -> ID=" + id + ", Department=" + department); } }
    public static void main(String[] args) {
        new Teacher("Mr. Kumar",101,"English").displayInfo();
        new Student("Riya",201,10).displayInfo();
        new Staff("Mr. Das",301,"Maintenance").displayInfo();
    }
}

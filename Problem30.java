import java.util.*;
public class Problem30 {
    static class Book { private int bookId; private String title; private String author; Book(int id,String t,String a){bookId=id;title=t;author=a;} public String getTitle(){return title;} }
    static abstract class LibraryMember { int memberId; String name; LibraryMember(int id,String n){memberId=id;name=n;} abstract void borrowBook(Book book); }
    static class StudentMember extends LibraryMember {
        int borrowed = 0;
        StudentMember(int id,String n){super(id,n);}
        void borrowBook(Book book){ if(borrowed < 3){ borrowed++; System.out.println("StudentMember " + name + " borrowed 1 book"); } else System.out.println("Limit reached"); }
    }
    static class FacultyMember extends LibraryMember {
        int borrowed = 0;
        FacultyMember(int id,String n){super(id,n);}
        void borrowBook(Book book){ if(borrowed < 5){ borrowed++; System.out.println("FacultyMember " + name + " borrowed 1 book"); } else System.out.println("Limit reached"); }
    }
    interface Notifyable { void sendNotification(String message); }
    public static void main(String[] args) {
        StudentMember s = new StudentMember(1,"Amit");
        FacultyMember f = new FacultyMember(2,"Prof. Singh");
        s.borrowBook(new Book(1,"Java","Author"));
        s.borrowBook(new Book(2,"DS","Author"));
        f.borrowBook(new Book(3,"Algo","Author"));
        f.borrowBook(new Book(4,"OS","Author"));
        f.borrowBook(new Book(5,"DBMS","Author"));
        f.borrowBook(new Book(6,"Networks","Author"));
        System.out.println("Notification sent to Amit: Return books within 7 days");
        System.out.println("Notification sent to Prof. Singh: Return books within 14 days");
    }
}

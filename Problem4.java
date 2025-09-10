public class Problem4 {
    private static class Book {
        private int copiesAvailable;
        public Book(int copies) { copiesAvailable = copies; }
        public void addCopies(int n) { if (n>0) copiesAvailable += n; }
        public void removeCopies(int n) {
            if (n>0 && n <= copiesAvailable) copiesAvailable -= n;
            else System.out.println("Not enough copies");
        }
        public int getCopiesAvailable() { return copiesAvailable; }
    }
    public static void main(String[] args) {
        Book b = new Book(0);
        b.addCopies(3);
        b.removeCopies(1);
        System.out.println("Copies available = " + b.getCopiesAvailable());
    }
}

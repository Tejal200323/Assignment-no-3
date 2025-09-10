public class Problem1 {
    private static class BankAccount {
        private double balance;
        public BankAccount(double balance) { this.balance = balance; }
        public void deposit(double amount) {
            if (amount > 0) balance += amount;
        }
        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) balance -= amount;
            else System.out.println("Insufficient balance");
        }
        public double getBalance() { return balance; }
    }
    public static void main(String[] args) {
        BankAccount a = new BankAccount(0);
        a.deposit(5000);
        a.withdraw(2000);
        System.out.println("Updated Balance = " + (int)a.getBalance());
    }
}

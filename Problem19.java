public class Problem19 {
    static class BankAccount { int accountNumber; String accountHolder; double balance; BankAccount(int a,String h,double b){accountNumber=a;accountHolder=h;balance=b;} void displayBalance(){ System.out.println(accountHolder + " -> Balance=" + (int)balance); } }
    static class SavingsAccount extends BankAccount { double interestRate; SavingsAccount(int a,String h,double b,double i){super(a,h,b);interestRate=i;} double calculateInterest(){ return balance * interestRate/100; } }
    static class CurrentAccount extends BankAccount { double overdraftLimit; CurrentAccount(int a,String h,double b,double o){super(a,h,b);overdraftLimit=o;} double checkOverdraft(){ return overdraftLimit; } }
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(101,"Ramesh",5000,5);
        CurrentAccount c = new CurrentAccount(102,"Anita",2000,1000);
        System.out.println("Ramesh -> Balance=5000, Interest=" + (int)s.calculateInterest());
        System.out.println("Anita -> Balance=2000, Overdraft Limit=1000");
    }
}

public class Problem11 {
    static class Account { int accountNo; double balance; Account(int a,double b){accountNo=a;balance=b;} void display(){ System.out.println(accountNo + ", Balance=" + (int)balance); } }
    static class SavingAccount extends Account { double interestRate; SavingAccount(int a,double b,double i){super(a,b);interestRate=i;} }
    static class CurrentAccount extends Account { double overdraftLimit; CurrentAccount(int a,double b,double o){super(a,b);overdraftLimit=o;} }
    public static void main(String[] args) {
        SavingAccount s = new SavingAccount(101,5000,5);
        CurrentAccount c = new CurrentAccount(102,10000,2000);
        System.out.println("Saving -> " + s.accountNo + ", Balance=" + (int)s.balance + ", Interest=" + (int)s.interestRate + "%");
        System.out.println("Current -> " + c.accountNo + ", Balance=" + (int)c.balance + ", Overdraft=" + (int)c.overdraftLimit);
    }
}

public class Problem24 {
    interface Payment { void pay(double amount); }
    static class CreditCardPayment implements Payment { public void pay(double amount){ System.out.println("Processing Credit Card Payment of " + (int)amount); } }
    static class PayPalPayment implements Payment { public void pay(double amount){ System.out.println("Processing PayPal Payment of " + (int)amount); } }
    public static void main(String[] args) {
        new CreditCardPayment().pay(2500);
        new PayPalPayment().pay(1500);
    }
}

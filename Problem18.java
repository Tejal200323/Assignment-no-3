public class Problem18 {
    static abstract class Payment { abstract void pay(); }
    static class CreditCardPayment extends Payment {
        String cardNumber; double amount;
        CreditCardPayment(String c,double a){cardNumber=c;amount=a;}
        void pay(){ System.out.println("Payment via Credit Card " + cardNumber + " -> Rs. " + (int)amount + " Paid"); }
    }
    static class UPIPayment extends Payment {
        String upiId; double amount;
        UPIPayment(String u,double a){upiId=u;amount=a;}
        void pay(){ System.out.println("Payment via UPI " + upiId + " -> Rs. " + (int)amount + " Paid"); }
    }
    public static void main(String[] args) {
        Payment p = new CreditCardPayment("1234567890123456",5000);
        p.pay();
        p = new UPIPayment("rahul@upi",2000);
        p.pay();
    }
}

abstract class Payment {
    abstract void pay(double amount);
}
class CreditCardPayment extends Payment {
    private String cardNumber;
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    @Override
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card: " + cardNumber);
    }
}
class UPIPayment extends Payment {
    private String upiId;
    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }
    @Override
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI: " + upiId);
    }
}
class NetBankingPayment extends Payment {
    private String bankName;
    public NetBankingPayment(String bankName) {
        this.bankName = bankName;
    }
    @Override
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Net Banking: " + bankName);
    }
}
class PaymentTest {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment("1234-5678-9012-3456");
        Payment p2 = new UPIPayment("divya@upi");
        Payment p3 = new NetBankingPayment("SBI");
        p1.pay(500);
        p2.pay(750);
        p3.pay(1200);
    }
}
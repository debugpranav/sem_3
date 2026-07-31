class PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processing generic payment of $" + amount);
    }
}

// Subclass for Credit Card payments
class CreditCardProcessor extends PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        double fee = amount * 0.02; // 2% credit card fee
        double total = amount + fee;
        System.out.println("Processing Credit Card payment...");
        System.out.println("Charged: $" + amount + " + $" + fee + " fee. Total: $" + total);
    }
}

// Subclass for PayPal payments
class PayPalProcessor extends PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        double flatFee = 0.50; // Fixed PayPal fee
        double total = amount + flatFee;
        System.out.println("Redirecting to PayPal secure gateway...");
        System.out.println("Charged: $" + amount + " + $" + flatFee + " fee. Total: $" + total);
    }
}

// Main class to run the simulation
public class ECommerceApp {
    public static void main(String[] args) {

        PaymentProcessor payment1 = new CreditCardProcessor();
        PaymentProcessor payment2 = new PayPalProcessor();

        System.out.println("--- Transaction 1 ---");
        payment1.processPayment(100.0);// Calls CreditCardProcessor logic

        System.out.println("\n--- Transaction 2 ---");
        payment2.processPayment(100.0);// Calls PayPalProcessor logic
    }
}
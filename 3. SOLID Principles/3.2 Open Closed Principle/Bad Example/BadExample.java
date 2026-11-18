// Bad Example - PaymentProcessor uses if-else chain
// Adding a new payment type requires modifying this class

public class BadExample {

    static class PaymentProcessor {
        public void processPayment(String paymentType, int amount) {
            if (paymentType.equals("UPI")) {
                System.out.println("Processing UPI payment of $" + amount);
                System.out.println("Payment processed successfully");
            } else if (paymentType.equals("credit_card")) {
                System.out.println("Processing credit card payment of $" + amount);
                System.out.println("Payment processed successfully");
            } else if (paymentType.equals("net_banking")) {
                System.out.println("Processing net banking payment of $" + amount);
                System.out.println("Payment processed successfully");
            } else {
                throw new IllegalArgumentException("Unsupported payment type");
            }
        }
    }

    public static void main(String[] args) {
        PaymentProcessor payP = new PaymentProcessor();
        payP.processPayment("UPI", 100);
        payP.processPayment("credit_card", 200);
    }
}


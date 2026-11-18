// Good Example - Open for extension, closed for modification
// New payment types can be added without modifying existing code

public class GoodExample {

    // Abstract payment method
    static abstract class PaymentMethod {
        abstract void pay(int amount);
    }

    static class UPIPayment extends PaymentMethod {
        @Override
        void pay(int amount) {
            System.out.println("Processing UPI payment of $" + amount);
            System.out.println("Payment processed successfully");
        }
    }

    static class CreditCardPayment extends PaymentMethod {
        @Override
        void pay(int amount) {
            System.out.println("Processing credit card payment of $" + amount);
            System.out.println("Payment processed successfully");
        }
    }

    static class NetBankingPayment extends PaymentMethod {
        @Override
        void pay(int amount) {
            System.out.println("Processing net banking payment of $" + amount);
            System.out.println("Payment processed successfully");
        }
    }

    static class PaymentProcessor {
        public void processPayment(PaymentMethod paymentMethod, int amount) {
            paymentMethod.pay(amount);
        }
    }

    public static void main(String[] args) {
        UPIPayment upiPayment = new UPIPayment();
        CreditCardPayment creditCardPayment = new CreditCardPayment();
        NetBankingPayment netBankingPayment = new NetBankingPayment();

        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment(upiPayment, 1000);
        paymentProcessor.processPayment(creditCardPayment, 2000);
    }
}


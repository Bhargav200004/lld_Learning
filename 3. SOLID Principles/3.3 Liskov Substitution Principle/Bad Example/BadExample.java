// Bad Example - FixedDepositAccount throws exception on withdraw,
// violating Liskov Substitution Principle

public class BadExample {

    static abstract class BankAccount {
        protected int balance;

        public BankAccount(int balance) {
            this.balance = balance;
        }

        abstract void withdraw(int amount);
        abstract void deposit(int amount);
    }

    static class SavingsAccount extends BankAccount {
        public SavingsAccount(int balance) {
            super(balance);
        }

        @Override
        void withdraw(int amount) {
            if (amount > balance) {
                System.out.println("Insufficient funds");
            } else {
                balance -= amount;
                System.out.println("Withdrew " + amount + ". New balance: " + balance);
            }
        }

        @Override
        void deposit(int amount) {
            balance += amount;
            System.out.println("Deposited " + amount + ". New balance: " + balance);
        }
    }

    static class FixedDepositAccount extends BankAccount {
        public FixedDepositAccount(int balance) {
            super(balance);
        }

        @Override
        void withdraw(int amount) {
            throw new UnsupportedOperationException("Withdrawals are not allowed from Fixed Deposit Account");
        }

        @Override
        void deposit(int amount) {
            balance += amount;
            System.out.println("Deposited " + amount + ". New balance: " + balance);
        }
    }

    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(1000);
        s.withdraw(500);  // Works fine
        s.deposit(500);   // Works fine

        FixedDepositAccount f = new FixedDepositAccount(2000);
        f.deposit(500);   // Works fine
        f.withdraw(500);  // Throws exception - violates LSP!
    }
}


public class Main {
    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount(1000.0);

        // Deposit money
        savingsAccount.deposit(500.0);
        // Withdraw money
        savingsAccount.withdraw(200.0);
        // Attempt to withdraw more than the balance
        savingsAccount.withdraw(2000.0);

        FixedDeposit fixedDeposit = new FixedDeposit(1000.0);
        fixedDeposit.deposit(500.0);
        fixedDeposit.deposit(300.0);
    }
}


// FixedDeposit extends Account directly - no withdraw method needed

public class FixedDeposit extends Account {
    public FixedDeposit(double balance) {
        super(balance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }

    // FixedDeposit does not support withdrawal, so we don't implement withdraw method here.
}


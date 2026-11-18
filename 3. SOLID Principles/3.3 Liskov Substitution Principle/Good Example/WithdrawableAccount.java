// WithdrawableAccount adds withdraw capability for accounts that support it

public abstract class WithdrawableAccount extends Account {
    public WithdrawableAccount(double balance) {
        super(balance);
    }

    public abstract void withdraw(double amount);
}


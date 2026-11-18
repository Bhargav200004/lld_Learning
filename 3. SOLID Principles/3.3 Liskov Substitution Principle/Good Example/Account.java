// Good Example - Account only defines deposit (common to all accounts)

public abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public abstract void deposit(double amount);
}


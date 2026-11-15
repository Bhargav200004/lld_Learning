from withdrawable_account import WithdrawableAccount

class SavingsAccount(WithdrawableAccount):
    def __init__(self, balance: float) -> None:
        super().__init__(balance)

    def withdraw(self, amount: float) -> None:
        if amount > self.balance:
            print("Insufficient funds")
        else:
            self.balance -= amount
            print(f"Withdrew {amount}. New balance: {self.balance}")

    def deposit(self, amount: float) -> None:
        self.balance += amount
        print(f"Deposited {amount}. New balance: {self.balance}")
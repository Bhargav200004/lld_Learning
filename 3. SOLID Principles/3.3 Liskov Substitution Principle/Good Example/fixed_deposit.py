from account import Account

class FixedDeposit(Account):
    def __init__(self, balance: float) -> None:
        super().__init__(balance)

    def deposit(self, amount: float) -> None:
        self.balance += amount
        print(f"Deposited {amount}. New balance: {self.balance}")

    # FixedDeposit does not support withdrawal, so we don't implement withdraw method here.
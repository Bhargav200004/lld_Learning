from abc import ABC, abstractmethod

class BankAccount(ABC):
    def __init__(self, balance: int) -> None:
        self.balance: int = balance

    @abstractmethod
    def withdraw(self,  amount: int) -> None:
        pass

    @abstractmethod
    def deposit(self, amount: int) -> None:
        pass


class SavingsAccount(BankAccount):
    def __init__(self, balance: int) -> None:
        super().__init__(balance)

    def withdraw(self, amount: int) -> None:
        if amount > self.balance:
            print("Insufficient funds")
        else:
            self.balance -= amount
            print(f"Withdrew {amount}. New balance: {self.balance}")

    def deposit(self, amount: int) -> None:
        self.balance += amount
        print(f"Deposited {amount}. New balance: {self.balance}")


class FixedDepositAccount(BankAccount):
    def __init__(self, balance: int) -> None:
        super().__init__(balance)

    def withdraw(self, amount: int) -> None:
        raise Exception("Withdrawals are not allowed from Fixed Deposit Account")

    def deposit(self, amount: int) -> None:
        self.balance += amount
        print(f"Deposited {amount}. New balance: {self.balance}")


s = SavingsAccount(1000)
s.withdraw(500)  # Works fine
s.deposit(500)  # Works fine

f = FixedDepositAccount(2000)
f.deposit(500)  # Works fine
f.withdraw(500)  # Raises an exception, violating Liskov Substitution Principle
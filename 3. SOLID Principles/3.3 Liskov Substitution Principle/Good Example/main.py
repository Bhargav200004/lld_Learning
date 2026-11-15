from savings_account import SavingsAccount
from fixed_deposit import FixedDeposit

savings_account = SavingsAccount(balance=1000.0)

# Deposit money
savings_account.deposit(500.0)
# Withdraw money
savings_account.withdraw(200.0)
# Attempt to withdraw more than the balance
savings_account.withdraw(2000.0)


fixed_deposit = FixedDeposit(balance=1000.0)
fixed_deposit.deposit(500.0)
fixed_deposit.deposit(300.0)

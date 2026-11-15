from abc import ABC, abstractmethod

class PaymentMethod(ABC):
    @abstractmethod
    def pay(self, amount: int) -> None:
        pass

class UPIPayment(PaymentMethod):
    def pay(self, amount: int) -> None:
        print(f"Processing UPI payment of ${amount}")
        print("Payment processed successfully")

class CreditCardPayment(PaymentMethod):
    def pay(self, amount: int) -> None:
        print(f"Processing credit card payment of ${amount}")
        print("Payment processed successfully")

class NetBankingPayment(PaymentMethod):
    def pay(self, amount: int) -> None:
        print(f"Processing net banking payment of ${amount}")
        print("Payment processed successfully")




class PaymentProcessor:
    def process_payment(self, payment_method: PaymentMethod, amount: int) -> None:
        payment_method.pay(amount)



UPI_payment = UPIPayment()
credit_card_payment = CreditCardPayment()
net_banking_payment = NetBankingPayment()

payment_processor = PaymentProcessor()
payment_processor.process_payment(UPI_payment, 1000)
payment_processor.process_payment(credit_card_payment, 2000)
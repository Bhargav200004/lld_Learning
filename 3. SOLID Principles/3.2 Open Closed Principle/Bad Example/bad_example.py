class PaymentProcessor:
    def process_payment(self, payment_type : str, amount : int):
        if payment_type == "UPI":
            print(f"Processing UPI payment of ${amount}")
            print("Payment processed successfully")
        elif payment_type == "credit_card":
            print(f"Processing credit card payment of ${amount}")
            print("Payment processed successfully")
        elif payment_type == "net_banking":
            print(f"Processing net banking payment of ${amount}")
            print("Payment processed successfully")
        else:
            raise ValueError("Unsupported payment type")

pay_p = PaymentProcessor()
pay_p.process_payment("UPI", 100)
pay_p.process_payment("credit_card", 200)
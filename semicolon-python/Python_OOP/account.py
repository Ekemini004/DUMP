
from decimal import Decimal

class Account:
    def __init__(self, name:str):
        self.name = name
        self.balance = Decimal("0.00")

    def deposit(self, amount: Decimal):
        self.balance += amount


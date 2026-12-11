import unittest
from decimal import Decimal
from account import Account



class testAccount(unittest.TestCase):


    def test_That_whenICreateAnAccount_Account_isCreated(self):
        account1 = Account("ekemini")


    def test_that_account_balance_is_zero(self):
        account = Account("Oladipupo")
        self.assertEqual(account.balance, Decimal(0.00))


    def test_that_when_deposit_5k_balance_is_5k(self):
        account1 = Account("Naafiza")      
        self.assertEqual(account1.balance, Decimal(0.00))   

        account1.deposit(5000.00)
        self.assertEqual(account1.balance, Decimal("5000.00"))

    def test_that_when_withdraw_3k_balance_is2k(self):
        account2 = Account("Tolola")
        account2.withdraw(Decimal(3000.00))
public class Account {

    private int balance = 0;

    public static void main(String[] args){


    }


    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {

        if (amount > 0) {
            balance += amount;
        }

    }

    public void withdraw(int amount) {

        if (amount > 0 && balance >= amount) {
            balance -= amount;
        }

    }

}

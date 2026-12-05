public class Enc {
    public static void main(String[] args) {
        Account a = new Account(1000);
        a.deposit(500);
        a.withdraw(200);
        a.withdraw(5000);
        System.out.println(a.getBalance());
    }
}

class Account {
    private int balance;

    public Account(int balance) {
        this.balance = balance;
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
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal refused");
        }
    }
}
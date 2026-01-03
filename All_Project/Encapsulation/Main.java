class BankAccount {
    private double balance;

    void deposit(double amount) {
        balance += amount;
    }

    double getBalance() {
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.deposit(5000);
        System.out.println("Balance: " + acc.getBalance());
    }
}
